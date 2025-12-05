# Contributor Quickstart Guide

## Repository Layout
- `.devcontainer`: the DevContainer for the whole project. Do not use package managers or other tools to install dependencies, enhance the devcontainer.json instead!
- `.github`: configure the GitHub integrations
- `.mvn`: the Maven wrapper. It MUST be used instead of the possibly available Maven installation of the host to increase consistency among the continuous integration and the developer experience.
- `doc`: all of the documentation: the most important document is "doc/TrueLayer_Software_Engineering_Challenge.pdf" as it contains the requirements for the project.
- `doc\adr`: the Architectural Decision Records for the project, avoid implementing anything which contaddicts any of the contained document. If you need to, stop and ask for guidance.
- `src`: the sources for the project as explained in the [Maven Standard Directory Layout](https://maven.apache.org/guides/introduction/introduction-to-the-standard-directory-layout.html)

## General Guidance
- Use Java 25.
- Read HELP.md for reference.

## Building and Testing
1. Run the tests:
   ```bash
   ././mvnw test
   ```
2. Build the project:
   ```bash
   ./mvnw clean build
   ```
