# Use a DevContainer

## Context and Problem Statement

As the reproducibility of the development environment is crucial when working as a team, I use a [DevContainer](https://containers.dev/).

## Considered Options

Explain how to setup the environment in the project's [README](../../README.md) file.

## Decision Outcome

Chosen option: "DevContainer", because:

* Providing *exact* instructions is harder then is seems because I don't really know the status of the environment of other developers, their habits, experience and limitations.
* Supporting multiple operating systems is even harder.
* [GitHub Codespaces](https://github.com/features/codespaces) or similar tools allow a smoother experience to anyone willing to contribute to the project.
* Docker is almost always available on modern development environment.
* In order to not let anyone behind, a developer can still open the project without a DevContainer and use the provided `<PROJECT_ROOT>/.devcontainer/devcontainer.json` file to manually install the set of required tools.
