# Auto-merge criteria

Arm native GitHub auto-merge only for a PR that meets the criteria for all PRs and the criteria for
its own author kind. Use the PR metadata to verify the author. Labels, titles, reviewers and commit
authors do not establish eligibility.

## All PRs

- The PR is open, ready for review (not a draft), comes from this repository and targets `master`.
- Gitar approved the current head under `.gitar/config/approve.md`. An approval of an earlier commit
  does not count.
- The PR does not change a file under `.gitar/`, `.github/` or `.githooks/` at the repository root, a
  file inside a `.claude/` directory at any depth, or an `AGENTS.md` or `CLAUDE.md` file at any depth.

## Renovate PRs

- The author is the Renovate GitHub App (`app/renovate`, login `renovate`).
- The head branch starts with `renovate/`.
- Gitar's risk assessment is not required.

## Remediation Agent PRs

- The author is the SonarQube Remediation Agent (`app/sonarqube-agent`, login `sonarqube-agent[bot]`).
- Gitar's own whole-PR risk assessment of the current head is **Low risk**. A missing, stale, pending,
  Medium or High assessment does not qualify.

## After arming

If auto-merge is already armed and a new commit makes a criterion false (for example, the risk of a
Remediation Agent PR rises to Medium or High), disable it. Re-check the criteria on every push.

Use **Squash and merge**. Do not merge directly or bypass branch rules. GitHub enforces required CI
checks.
