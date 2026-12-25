# Contributing to the JestChest Android TV app

Small fixes, documentation improvements, and reproducible bug reports are welcome. For a new feature or behavior change, open an issue before writing the patch so we can agree on scope.

## Report an issue

Check for an existing report. Describe what you expected, what happened, your environment, and the smallest way to reproduce the problem. Follow the project notes below and share only redacted logs or sample data. Report security issues privately as described in the [Security policy](SECURITY.md).

## Send a pull request

1. Follow the setup instructions in the README and branch from the default branch.
2. Keep the change focused. Explain why it is needed and link the relevant issue.
3. Run the relevant checks or manual reproduction. Say what passed and what you could not test. Add or update tests or documentation when they would help.
4. Identify any third-party code, data, or assets and their licenses. Submit only material you have permission to share. Do not include secrets or private information.

## Project-specific checks

Include the TV version, device or emulator, and compatible game server/client versions. For changes to the game session or remote controls, test with a shared TV and two phone clients where possible, including reconnect or backgrounding. Propose protocol changes before implementation.

Keep the following out of public issues, PRs, and fixtures: server credentials, real player submissions, and names or game-pack assets you do not have permission to share.

## Game modules

Propose a module through an issue before submitting an implementation. Describe the game flow, interface changes, and who owns the code and assets. Do not assume a contribution to this launcher grants rights over the game engine or other packs.
