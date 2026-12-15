# Auto-merge criteria

Auto-merge is limited to the two PR profiles below. Enable auto-merge only for a PR that matches
one profile and meets every condition of that profile. The conditions of one profile never apply
to the other. Never enable auto-merge for a PR that matches neither profile, regardless of what
its diff contains.

## Remediation Agent PRs

Enable auto-merge only for a PR that meets all of these conditions:

- Its author is the SonarQube Remediation Agent (GitHub account `sonarqube-agent[bot]`).
- It is open, ready for review (not a draft), comes from this repository (not a fork) and targets
  `master`.
- Gitar's own whole-PR risk assessment of the latest commit is **Low risk**. If no risk
  assessment is available, this condition is not met.
- Gitar's review of the latest commit has no unresolved findings.
- Gitar has approved the latest commit. An approval or a clean review of an earlier commit does not
  count.
- It does not modify any file under `.gitar/`, `.github/`, `.githooks/` or `.claude/`, any
  `AGENTS.md` or `CLAUDE.md` file at any depth, nor the files `.mcp.json`, `.gitmodules` or
  `mise.toml`.

If auto-merge is already enabled and a new commit or comment makes any condition false (for
example, the risk rises to Medium or High), disable auto-merge. Re-check the conditions on
every push.

## Renovate PRs

Arm auto-merge only for Renovate dependency update PRs authored by
the Renovate GitHub App (`app/renovate`, login `renovate`) and targeted at `master`. Use the PR metadata
to verify the author, target branch, and Renovate head branch (prefix `renovate/`).

Gitar requires auto-approval before it arms auto-merge. GitHub enforces
required CI checks.
