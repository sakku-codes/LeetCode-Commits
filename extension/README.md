# LeetCode Accepted → GitHub (Java)

A Chrome/Edge Manifest V3 extension that watches LeetCode submissions and uploads a Java solution after the page reports an **Accepted** verdict.

Target repository: [sakku-codes/LeetCode-Commits](https://github.com/sakku-codes/LeetCode-Commits)

## Architecture

1. `content.js` runs only on `https://leetcode.com/*`.
2. It notices a user click on the Submit button.
3. It waits for a newly-rendered Accepted verdict, confirms Java is selected, and reads the visible editor source.
4. It sends problem metadata and source to the extension service worker.
5. `background.js` validates the payload, checks for a duplicate, and calls GitHub's Contents API.
6. It creates or updates:
   - `accepted-submissions/<problem-slug>/Solution.java`
   - `accepted-submissions/<problem-slug>/problem.json`

The two files are uploaded as two GitHub Contents API operations (therefore two commits). Existing files are updated rather than creating duplicate paths.

## Security model

- No LeetCode session cookie or CSRF token is read or stored.
- The GitHub token is entered in the extension popup and stored in `chrome.storage.local` on this browser.
- The token is used only by the extension service worker and sent only to `https://api.github.com`.
- The content script cannot read the token.
- The extension has no remote code, analytics, third-party libraries, or external server.
- Create a **fine-grained personal access token** restricted to only `LeetCode-Commits`, with **Contents: Read and write**. Do not grant administration, workflow, or unrelated repository permissions.
- Anyone who can inspect or compromise this browser profile may be able to access locally stored extension data. Remove the token from the popup if the browser/device is shared or compromised. For a public distributed extension, use a GitHub App/OAuth flow rather than asking users to paste tokens.

## Install locally (Chrome or Edge)

1. Create a fine-grained token at GitHub → Settings → Developer settings → Personal access tokens → Fine-grained tokens.
2. Set resource owner to `sakku-codes`, repository access to **Only select repositories** → `LeetCode-Commits`.
3. Grant **Contents: Read and write**. Generate and copy the token once.
4. Open `chrome://extensions` (Chrome) or `edge://extensions` (Edge).
5. Enable **Developer mode**.
6. Choose **Load unpacked** and select this `extension` folder.
7. Open the extension popup and save the token.
8. Open a LeetCode problem, choose Java, submit, and wait for the Accepted verdict.

## Important limitations

LeetCode's page UI is not a stable public integration API. This version detects the verdict and extracts source from the visible editor DOM. LeetCode may change its UI or editor implementation; if so, detection or code extraction can fail safely and report a status rather than upload an empty file.

Keep the problem editor visible and fully loaded during submission. This initial version supports Java only. Test with a problem you have already solved and inspect the resulting files and commits before relying on it.

## Data written

Example `problem.json`:

```json
{
  "problem": "1. Two Sum",
  "problemNumber": 1,
  "slug": "two-sum",
  "url": "https://leetcode.com/problems/two-sum/",
  "language": "Java",
  "verdict": "Accepted",
  "acceptedAt": "2026-01-01T12:00:00.000Z",
  "sourceFile": "Solution.java"
}
```

No code is uploaded unless the extension sees a Submit click followed by an Accepted verdict and can confirm Java plus non-empty source.
