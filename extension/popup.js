const tokenInput = document.getElementById("token");
const statusBox = document.getElementById("status");

async function refresh() {
  const data = await chrome.storage.local.get(["githubToken", "lastStatus", "lastStatusAt"]);
  statusBox.textContent = data.githubToken
    ? (data.lastStatus || "GitHub token is configured. Open LeetCode and submit a Java solution.")
    : "GitHub token not configured.";
}

document.getElementById("save").addEventListener("click", async () => {
  const token = tokenInput.value.trim();
  if (!/^github_pat_[A-Za-z0-9_]+$/.test(token)) {
    statusBox.textContent = "This does not look like a fine-grained GitHub token (expected prefix github_pat_).";
    return;
  }
  await chrome.storage.local.set({ githubToken: token });
  tokenInput.value = "";
  statusBox.textContent = "Token saved in this browser's extension storage.";
});

document.getElementById("remove").addEventListener("click", async () => {
  await chrome.storage.local.remove("githubToken");
  tokenInput.value = "";
  statusBox.textContent = "Saved GitHub token removed.";
});

refresh();