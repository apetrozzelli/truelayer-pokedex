# apetrozzelli/truelayer-pokedex

## TrueLayer's Software Engineering Challenge - Alessandro Petrozzelli

This repository, https://github.com/apetrozzelli/truelayer-pokedex, implements the TrueLayer's Software Engineering code challenge.
The documentation is available as a PDF at [/doc/TrueLayer-_Software_Engineering_Challenge.pdf](./doc/TrueLayer-_Software_Engineering_Challenge.pdf).

The project aims at documenting the process and the decisions I made through [Architectural Decision Records](https://adr.github.io/): you can read them in the [doc/adr](./doc/adr/) folder.

You can also use GitHub Codespaces to contribute to the project clicking on the badge below:

[![Open in GitHub Codespaces](https://github.com/codespaces/badge.svg)](https://codespaces.new/apetrozzelli/truelayer-pokedex?quickstart=1)

## Preparation steps

1. Assuming [GitHub](https://cli.github.com/) CLI is already available in the environment, you can create a new repo just replying to a few questions:

```
gh repo create
```

2. Setup the DevContainer configuration (loosely) following the instructions available at: [Setting up a Java project for GitHub Codespaces](https://docs.github.com/en/codespaces/setting-up-your-project-for-codespaces/adding-a-dev-container-configuration/setting-up-your-java-project-for-codespaces)

3. Setup the project and document it

4. Let the AI agents do their magic!

    * remember to perform the login command in the VSCode Terminal in order to interact with GitHub APIs through the command line within the dev container:
    ```
    gh auth login
    ```