# apetrozzelli/truelayer-pokedex

## TrueLayer's Software Engineering Challenge - Alessandro Petrozzelli

This repository, https://github.com/apetrozzelli/truelayer-pokedex, implements the TrueLayer's Software Engineering code challenge.

The project aims at documenting the process and the decisions I made through [Architectural Decision Records](https://adr.github.io/): you can read them in the [doc/adr](./doc/adr/) folder.

You can also use GitHub Codespaces to contribute to the project clicking on the badge below:

[![Open in GitHub Codespaces](https://github.com/codespaces/badge.svg)](https://codespaces.new/apetrozzelli/truelayer-pokedex?quickstart=1)

## How to build and run it

### If you use GitHub Codespaces or VSCode and the Dev Container

Everything is already setup for you to run the build steps with:

```
./mvnw clean verify
```

When you want to execute the service, just run (assuming the version you just built is *0.0.1-SNAPSHOT*):

```
java -jar target/pokedex-0.0.1-SNAPSHOT.jar
```

> This command will start the server and keep it running until you hit CTRL+C.

Just point your browser to e.g.: http://localhost:5000/pokemon/translated/Alessandro or play with the [provided HTTPie Collection](./doc/HTTPIE_COLLECTION.md).

### If you wish to use Docker on your host

Just execute the following commands in order:
```
# build the code and tag the image as pokedex:latest
docker build -t pokedex:latest .
# execute the container and bind port 5000 on the host to the 5000 in the container
docker run -p 5000:5000 pokedex:latest
```

### If you wish to use your own development environment on the host

Requirements: JDK 25 installed and JAVA_HOME properly configured, e.g.: [Temurin 25](https://adoptium.net/temurin/releases/?version=25).

Then you can execute the exact same steps explained previously in the "If you use GitHub Codespaces or VSCode and the Dev Container" section.

### For developers

To debug the server just run (hot-reload included):

```
./mvnw spring-boot:run
```

## Assignment details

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
5. Let's start coding the solution for the assignment while documenting the process.

    5.1 Implemented the "Endpoint 1 - Basic Pokemon Information"
    5.2 Implemented the "Endpoint 2 - Translated Pokemon Description"
