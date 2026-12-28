"use strict";

const OWNER = "sakku-codes";
const REPOSITORY = "LeetCode-Commits";
const BRANCH = "main";
const API = "https://api.github.com";
const PROCESSED_KEY = "processedSubmissionKeys";

chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
  if (message?.type === "LC_SYNC_STATUS") {
    chrome.storage.local.set({ lastStatus: message.message, lastStatusAt: new Date().toISOString() });
    return;
  }

  if (message?.type !== "LC_ACCEPTED_JAVA") return;

  // Accept submission payloads only from the LeetCode content script.
  if (!sender.url || !sender.url.startsWith("https://leetcode.com/")) {
    sendResponse({ message: "Rejected message from an untrusted page." });
    return;
  }

  handleAcceptedSubmission(message.payload)
    .then((result) => sendResponse({ message: result }))
    .catch((error) => sendResponse({ message: "GitHub sync failed: " + error.message }));

  return true;
});

async function handleAcceptedSubmission(payload) {
  validatePayload(payload);

  const { githubToken } = await chrome.storage.local.get("githubToken");
  if (!githubToken) throw new Error("Add a GitHub token in the extension popup first.");

  const submissionKey = await sha256([
    payload.slug,
    payload.title,
    payload.code
  ].join("\n"));

  const stored = await chrome.storage.local.get(PROCESSED_KEY);
  const processed = stored[PROCESSED_KEY] || [];
  if (processed.includes(submissionKey)) {
    return "This exact accepted solution was already synced. No duplicate commit was created.";
  }

  const folder = `accepted-submissions/${safeSegment(payload.slug)}`;
  const sourcePath = `${folder}/Solution.java`;
  const metadataPath = `${folder}/problem.json`;

  const metadata = {
    problem: payload.title,
    problemNumber: payload.number,
    slug: payload.slug,
    url: payload.url,
    language: "Java",
    verdict: "Accepted",
    acceptedAt: payload.acceptedAt,
    sourceFile: "Solution.java"
  };

  await upsertGithubFile({
    token: githubToken,
    path: sourcePath,
    content: payload.code.endsWith("\n") ? payload.code : payload.code + "\n",
    message: `Add accepted Java solution: ${payload.title}`
  });

  await upsertGithubFile({
    token: githubToken,
    path: metadataPath,
    content: JSON.stringify(metadata, null, 2) + "\n",
    message: `Add problem metadata: ${payload.title}`
  });

  const nextProcessed = [...processed, submissionKey].slice(-500);
  await chrome.storage.local.set({
    [PROCESSED_KEY]: nextProcessed,
    lastStatus: `Synced Accepted: ${payload.title}`,
    lastStatusAt: new Date().toISOString()
  });

  return `Committed ${payload.title} to GitHub: ${sourcePath} and problem.json`;
}

function validatePayload(payload) {
  if (!payload || typeof payload !== "object") throw new Error("Missing submission data.");
  if (typeof payload.code !== "string" || !payload.code.trim()) throw new Error("Java source code is empty.");
  if (payload.code.length > 200000) throw new Error("Source code is unexpectedly large; refusing to upload.");
  if (typeof payload.slug !== "string" || !/^[a-z0-9-]+$/i.test(payload.slug)) {
    throw new Error("Invalid LeetCode problem slug.");
  }
  if (typeof payload.title !== "string" || !payload.title.trim()) throw new Error("Problem title is missing.");
  if (typeof payload.url !== "string" || !/^https:\/\/leetcode\.com\/problems\/[a-z0-9-]+\/?$/i.test(payload.url)) {
    throw new Error("Invalid LeetCode problem URL.");
  }
}

function safeSegment(value) {
  return value.toLowerCase().replace(/[^a-z0-9-]/g, "-").replace(/-+/g, "-").replace(/^-|-$/g, "");
}

async function githubRequest(path, token, options = {}) {
  const response = await fetch(API + path, {
    ...options,
    headers: {
      "Accept": "application/vnd.github+json",
      "Authorization": `Bearer ${token}`,
      "X-GitHub-Api-Version": "2022-11-28",
      ...(options.headers || {})
    }
  });

  if (response.status === 404) return null;
  const body = await response.json().catch(() => ({}));
  if (!response.ok) {
    const detail = body.message || response.statusText;
    throw new Error(`GitHub API ${response.status}: ${detail}`);
  }
  return body;
}

async function upsertGithubFile({ token, path, content, message }) {
  const encodedPath = path.split("/").map(encodeURIComponent).join("/");
  const endpoint = `/repos/${OWNER}/${REPOSITORY}/contents/${encodedPath}`;
  const existing = await githubRequest(`${endpoint}?ref=${BRANCH}`, token);
  const body = {
    message,
    content: toBase64Utf8(content),
    branch: BRANCH
  };
  if (existing?.sha) body.sha = existing.sha;

  await githubRequest(endpoint, token, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(body)
  });
}

function toBase64Utf8(value) {
  const bytes = new TextEncoder().encode(value);
  let binary = "";
  for (const byte of bytes) binary += String.fromCharCode(byte);
  return btoa(binary);
}

async function sha256(value) {
  const bytes = new TextEncoder().encode(value);
  const digest = await crypto.subtle.digest("SHA-256", bytes);
  return [...new Uint8Array(digest)].map((byte) => byte.toString(16).padStart(2, "0")).join("");
}