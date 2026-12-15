# Auto-merge criteria

Arm native GitHub auto-merge only when all these conditions are met:

- The PR author is Renovate (`app/renovate`, login `renovate`) or the SonarQube Remediation Agent
  (`app/sonarqube-agent`, login `sonarqube-agent[bot]`). Use the PR metadata to verify the author.
  Labels, titles, reviewers and commit authors do not establish eligibility.
- The PR is open, ready for review (not a draft), comes from this repository and targets `master`.
- A Renovate PR has a head branch that starts with `renovate/`.
- Gitar approved the current head under `.gitar/config/approve.md`. An approval of an earlier commit
  does not count.
- For a PR of the Remediation Agent, Gitar's own whole-PR risk assessment of the current head is
  **Low risk**. A missing, stale, pending, Medium or High assessment does not qualify.
- The PR does not change a file under `.gitar/`, `.github/` or `.githooks/` at the repository root, a
  file inside a `.claude/` directory at any depth, or an `AGENTS.md` or `CLAUDE.md` file at any depth.

If auto-merge is already armed and a new commit makes any condition false (for example, the risk rises
to Medium or High), disable it. Re-check the conditions on every push.

Use **Squash and merge**. Do not merge directly or bypass branch rules. GitHub enforces required CI
checks.
