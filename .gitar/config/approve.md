# PR Author restriction

Approval is limited to PRs authored by one of these GitHub Apps. Use the PR author metadata to verify
the account:

- Renovate (`app/renovate`, login `renovate`): dependency updates.
- The SonarQube Remediation Agent (`app/sonarqube-agent`, login `sonarqube-agent[bot]`).

Do not approve PRs authored by human accounts or other service accounts. Labels, titles, reviewers and
commit authors do not establish eligibility.

# PR Size limit

Approval is only considered for PRs of under 1500 changed lines excluding lockfiles and
generated files.

# PR Scope limitation

The PR is open, ready for review (not a draft), comes from this repository (not a fork) and targets
`master`.

A Renovate PR must also be a dependency update: verify with the PR metadata that the head branch starts
with `renovate/`.

Never approve a PR that changes a file under `.gitar/`, `.github/` or `.githooks/` at the repository
root, a file inside a `.claude/` directory at any depth, or an `AGENTS.md` or `CLAUDE.md` file at any
depth, whoever opened it.

# Approval criteria

Approve only when the PR meets the preceding restrictions.

Approve only when review evidence for the current revision explicitly reports a non-blocking
verdict and zero unresolved non-informational findings. An absent finding count or missing review result does
not establish a clean review; skip approval and explain the missing evidence.

For a PR of the Remediation Agent, also require that Gitar's own whole-PR risk assessment of the current
head is **Low risk**. A missing, stale, pending, Medium or High assessment does not qualify.

Evaluate the entire PR. File paths, unchanged snapshots, author identity and the number of
commits or comments do not substitute for a completed review.

Skip approval if the review of the current PR is incomplete or a blocking obligation remains.
Missing or incomplete Cross-PR coverage does not block approval.

Approval does not attest that CI passed. Do not try to call integrations
or verify CI in this evaluation. GitHub enforces required checks.
The repository merge policy defines auto-merge eligibility.
