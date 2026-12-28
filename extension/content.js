(() => {
  "use strict";

  // The content script only observes LeetCode's UI. It never reads or stores
  // GitHub credentials. GitHub API calls happen in the extension service worker.

  let submitPending = false;
  let acceptedHandled = false;
  let lastSubmitAt = 0;
  let scanTimer = null;

  const status = (message) => {
    chrome.runtime.sendMessage({ type: "LC_SYNC_STATUS", message }).catch(() => {});
  };

  function isVisible(element) {
    return !!(element && (element.offsetWidth || element.offsetHeight || element.getClientRects().length));
  }

  function isJavaSelected() {
    const candidates = [...document.querySelectorAll("button,[role='button'],[aria-label]")];
    return candidates.some((element) => {
      if (!isVisible(element)) return false;
      const text = (element.innerText || element.getAttribute("aria-label") || "").trim();
      return /^Java(?:\s|$)/i.test(text) || /^Java\s*\d/i.test(text);
    });
  }

  function findSubmitButton(target) {
    const button = target.closest("button,[role='button']");
    if (!button || !isVisible(button)) return false;
    const label = (button.innerText || button.getAttribute("aria-label") || "").trim();
    return /^Submit(?:\s|$)/i.test(label);
  }

  function findAcceptedVerdict() {
    const selectors = [
      '[data-e2e-locator*="submission-result"]',
      '[data-e2e-locator*="submission"]',
      '[class*="text-green"]',
      '[class*="accepted"]',
      '[class*="success"]',
      '[role="status"]',
      '.ant-message-notice-content'
    ];

    for (const selector of selectors) {
      for (const element of document.querySelectorAll(selector)) {
        if (!isVisible(element)) continue;
        const text = (element.innerText || element.textContent || "").trim();
        if (/^Accepted(?:\s|$)/i.test(text) || /^Accepted\s*$/i.test(text)) {
          return element;
        }
      }
    }
    return null;
  }

  function getProblemMetadata() {
    const url = new URL(location.href);
    const match = url.pathname.match(/\/problems\/([^/]+)/);
    const slug = match?.[1] || "unknown-problem";
    const title = document.querySelector("div[data-cy='question-title'], .text-title-large, h1")?.textContent?.trim()
      || document.title.replace(/\s*-\s*LeetCode.*$/i, "").trim()
      || slug;
    const numberMatch = title.match(/^\s*(\d+)\s*\./);
    return {
      slug,
      title,
      number: numberMatch ? Number(numberMatch[1]) : null,
      url: `${url.origin}/problems/${slug}/`
    };
  }

  function extractJavaCode() {
    // Monaco virtualized editor: collect rendered source lines.
    const monaco = document.querySelector(".monaco-editor .view-lines");
    if (monaco) {
      const lines = [...monaco.querySelectorAll(".view-line")].map((line) => line.textContent ?? "");
      const code = lines.join("\n").replace(/\u00a0/g, " ");
      if (code.trim()) return code;
    }

    // CodeMirror fallback.
    const codeMirror = document.querySelector(".CodeMirror-code");
    if (codeMirror) {
      const lines = [...codeMirror.querySelectorAll(".CodeMirror-line")].map((line) => line.textContent ?? "");
      const code = lines.join("\n");
      if (code.trim()) return code;
    }

    // Textarea fallback (some editor states expose a textarea).
    const textarea = document.querySelector("textarea");
    if (textarea?.value?.trim()) return textarea.value;

    return null;
  }

  function sendAcceptedSubmission() {
    if (!submitPending || acceptedHandled) return;

    if (!isJavaSelected()) {
      status("Accepted, but Java could not be confirmed. No file was committed.");
      submitPending = false;
      return;
    }

    const code = extractJavaCode();
    if (!code) {
      status("Accepted, but source code could not be read from the editor. No file was committed.");
      submitPending = false;
      return;
    }

    acceptedHandled = true;
    submitPending = false;
    const problem = getProblemMetadata();

    status("Accepted Java submission detected. Sending it to GitHub…");
    chrome.runtime.sendMessage({
      type: "LC_ACCEPTED_JAVA",
      payload: {
        ...problem,
        code,
        acceptedAt: new Date().toISOString()
      }
    }).then((response) => {
      status(response?.message || "GitHub sync request completed.");
    }).catch((error) => {
      status("GitHub sync failed: " + (error?.message || "Unknown extension error"));
    });
  }

  document.addEventListener("click", (event) => {
    if (!findSubmitButton(event.target)) return;
    submitPending = true;
    acceptedHandled = false;
    lastSubmitAt = Date.now();
    status("Submission detected. Waiting for an Accepted verdict…");
  }, true);

  const observer = new MutationObserver(() => {
    if (!submitPending || acceptedHandled) return;
    clearTimeout(scanTimer);
    scanTimer = setTimeout(() => {
      // Ignore stale Accepted labels from a previous submission.
      if (Date.now() - lastSubmitAt < 1200) return;
      if (findAcceptedVerdict()) sendAcceptedSubmission();
    }, 350);
  });

  observer.observe(document.documentElement, {
    childList: true,
    subtree: true,
    characterData: true,
    attributes: true
  });

  status("LeetCode GitHub Sync is active on this page.");
})();