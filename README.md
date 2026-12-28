# LeetCode Commits

**A version-controlled archive of my LeetCode problem-solving journey.**

Solutions, learnings, and reflections from DSA practice, primarily in Java.

[![Java](https://img.shields.io/badge/Language-Java-orange?logo=openjdk)](https://www.java.com/)
[![GitHub Actions](https://img.shields.io/badge/Automation-GitHub_Actions-2088FF?logo=githubactions)](https://github.com/features/actions)

---

## About

This repository stores my submitted LeetCode solutions in GitHub, creating a searchable, version-controlled record of my coding practice.

It is focused on **code and submission history**. Detailed explanations, alternative approaches, complexity analysis, mistakes, and revision tracking belong in my separate study notes.

## What is included

- Problem-wise folders named by problem number and title.
- Java as the primary solution language.
- Git commit history for repository changes.
- Automated submission synchronization through GitHub Actions.

## Repository structure

    LeetCode-Commits/
    ├── .github/
    │   └── workflows/
    │       └── leetcode-sync.yml
    ├── 0001-two-sum/
    ├── 0014-longest-common-prefix/
    ├── 0015-3sum/
    ├── 0049-group-anagrams/
    ├── ...
    └── README.md

Each numbered folder represents a LeetCode problem. The sync action generates the submission files. Avoid renaming or restructuring generated folders unless the effect on future synchronization is understood.

## Language

| Language | Usage |
|---|---|
| Java | Primary language for submitted solutions |

## Instant Accepted-submission sync (browser extension)

A local Chrome/Edge extension is available in the [`extension/` folder](./extension/README.md). It watches for a Submit click followed by an Accepted verdict, confirms Java is selected, and uploads the source plus problem metadata to `accepted-submissions/`.

This is separate from the weekly GitHub Actions sync. It requires local installation and a fine-grained GitHub token. See the [extension setup and security notes](./extension/README.md).

## Automatic synchronization

This repository uses [joshcai/leetcode-sync](https://github.com/joshcai/leetcode-sync), configured in the file:

**.github/workflows/leetcode-sync.yml**

### Schedule

The workflow runs every **Saturday at 08:00 UTC (13:30 IST)**. It can also be triggered manually.

To run it manually:

1. Open the repository's **Actions** tab.
2. Select **LeetCode Sync**.
3. Select **Run workflow**.

### Required repository secrets

The workflow reads these secrets from **Settings → Secrets and variables → Actions**:

- LEETCODE_SESSION
- LEETCODE_CSRF_TOKEN

These are authentication credentials. Keep them private. Never put their values in source files, commits, or screenshots.

> A green workflow check confirms that the action completed. Check the run logs and repository contents to verify which submissions were synchronized.

## How to browse

1. Browse the numbered folders or use GitHub's **Go to file** search.
2. Open a problem folder to inspect its submitted solution.
3. Use the problem number and title to find the original challenge on LeetCode.
4. Review the commit history to see repository updates.

## Learning workflow

For problems worth revisiting, my separate study notes track:

- Topic and problem pattern
- Initial and optimized approaches
- Time and space complexity
- Whether the problem was solved independently or with hints
- Mistakes, key takeaways, and revision status

This keeps the GitHub repository focused on code while preserving deeper learning notes separately.

## Profiles

- **GitHub:** [@sakku-codes](https://github.com/sakku-codes)
- **LeetCode:** [@sakshamgarg247](https://leetcode.com/u/sakshamgarg247/)

---

*Learning through problem solving, one submission at a time.*
