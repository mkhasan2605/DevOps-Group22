# Contributing to Group 22 – Population Information System

Thanks for helping. This guide covers how the team works; [SETUP.md](SETUP.md) has the full
installation steps and commands.

## Before you start

- Follow the [Code of Conduct](CODE_OF_CONDUCT.md).
- Set up Java 17, Maven, Docker and IntelliJ as described in [SETUP.md](SETUP.md).
- Every change starts from a GitHub Issue on the project board. Assign it to yourself and move it
  to *In Progress*.

## Branches

We use GitFlow:

| Branch      | Purpose                                                |
|-------------|--------------------------------------------------------|
| `master`    | Released code only. Never commit to it directly.       |
| `release`   | Prepares a release from `develop`.                     |
| `develop`   | Integration branch. All feature PRs target it.         |
| `feature/*` | One branch per issue, created from `develop`.          |

```bash
git switch develop
git pull
git switch -c feature/<short-description>
```

## Making changes

- Keep each commit small, with a short message in the imperative, e.g. `Add R12 top N query`.
- Follow the existing Java style: braces on every block, Javadoc on public classes and methods,
  short comments only where the code is not obvious.
- Add or update tests with every change:
  - unit tests in `*Test.java`, run with `mvn test`
  - integration tests in `*IT.java`, run with `mvn verify` against the Docker database
- Run PMD in IntelliJ (**Tools → Run PMD → Pre Defined**) and fix new violations before pushing.

## Pull requests

1. Push your branch and open a PR into `develop`.
2. Fill in the PR template and add `Closes #<issue>` so the issue closes on merge.
3. Make sure GitHub Actions passes (unit tests, integration tests and build).
4. Two approvals are needed before merging. Reviewers check the template checklist.
5. Merge with a merge commit, then delete the branch and move the card to *Done*.

## Reporting bugs

Open **Issues → New issue → Bug report**. Give the steps to reproduce, the expected and actual
results, and your environment. The `bug` label is added for you; the team then updates the state
label (for example `confirmed` or `in progress`) as the bug is worked on.
