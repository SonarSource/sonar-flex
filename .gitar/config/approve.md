# Auto-approval criteria

Two kinds of PR can be approved, each under its own criteria: Renovate dependency updates and
Remediation Agent PRs. Use the PR author metadata to verify the account. Labels, titles, reviewers and
commit authors do not establish eligibility. Do not approve PRs authored by human accounts or other
service accounts.

## All PRs

- The PR is open, ready for review (not a draft), comes from this repository (not a fork) and targets
  `master`.
- The PR has under 1500 changed lines excluding lockfiles and generated files.
- The PR does not change a file under `.gitar/`, `.github/` or `.githooks/` at the repository root, a
  file inside a `.claude/` directory at any depth, or an `AGENTS.md` or `CLAUDE.md` file at any depth.
- Review evidence for the current revision explicitly reports a non-blocking verdict and zero
  unresolved non-informational findings. An absent finding count or missing review result does not
  establish a clean review; skip approval and explain the missing evidence.
- The review of the current PR is complete and no blocking obligation remains. Missing or incomplete
  Cross-PR coverage does not block approval.

## Renovate PRs

- The author is the Renovate GitHub App (`app/renovate`, login `renovate`).
- The head branch starts with `renovate/`.
- Gitar's risk assessment is not required.

## Remediation Agent PRs

- The author is the SonarQube Remediation Agent (`app/sonarqube-agent`, login `sonarqube-agent[bot]`).
- Gitar's own whole-PR risk assessment of the current head is **Low risk**. A missing, stale, pending,
  Medium or High assessment does not qualify.

## Notes

Evaluate the entire PR. File paths, unchanged snapshots, author identity and the number of commits or
comments do not substitute for a completed review.

Approval does not attest that CI passed. Do not try to call integrations or verify CI in this
evaluation. GitHub enforces required checks. The repository merge policy defines auto-merge
eligibility.
