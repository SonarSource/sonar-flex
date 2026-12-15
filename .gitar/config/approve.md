# Auto-approval criteria

Auto-approval is limited to the two PR profiles below. A PR is eligible only when it matches one
profile and meets every criterion of that profile. The criteria of one profile never apply to the
other. Do not auto-approve a PR that matches neither profile; leave it to a human/org default.

## Remediation Agent PRs

A PR is safe to auto-approve when all of the following are true:

- It was opened by the Remediation Agent's production bot, `sonarqube-agent[bot]`.
- It is open, ready for review (not a draft), comes from this repository (not a fork) and targets
  `master`.
- Gitar's own whole-PR risk assessment of the current head is **Low risk**. If no risk assessment is
  available, this criterion is not met.
- Review evidence for the current head explicitly reports a non-blocking verdict and zero unresolved
  non-informational findings. The review of the current head is complete. An absent finding count or
  missing review result does not establish a clean review.
- The PR does not modify any file under `.gitar/`, `.github/`, `.githooks/` or `.claude/`, any
  `AGENTS.md` or `CLAUDE.md` file at any depth, nor the files `.mcp.json`, `.gitmodules` or
  `mise.toml`. PRs touching these paths are never auto-approved, regardless of risk rating.

Do not auto-approve a `sonarqube-agent[bot]` PR at any other risk rating.

## Renovate PRs

### PR Author restriction

Approval is limited to Renovate dependency update PRs authored by the Renovate
GitHub App (`app/renovate`, login `renovate`). Use the PR author metadata to verify the account.

### PR Size limit

Approval is only considered for PRs of under 1500 changed lines excluding lockfiles and
generated files.

### PR Scope limitation

Only Renovate dependency updates are eligible for approval. Verify with the PR metadata that the
head branch starts with `renovate/` and that the PR targets `master`.

### Approval criteria

Approve only when the PR meets the preceding restrictions.

Approve only when review evidence for the current revision explicitly reports a non-blocking
verdict and zero unresolved non-informational findings. An absent finding count or missing review result does
not establish a clean review; skip approval and explain the missing evidence.

Evaluate the entire PR. File paths, unchanged snapshots, author identity and the number of
commits or comments do not substitute for a completed review.

Skip approval if the review of the current PR is incomplete or a blocking obligation remains.
Missing or incomplete Cross-PR coverage does not block approval.

Approval does not attest that CI passed. Do not try to call integrations
or verify CI in this evaluation. GitHub enforces required checks.
The repository merge policy defines auto-merge eligibility.
