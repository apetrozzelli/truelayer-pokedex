# Adopt the API-first approach and automate boiler-plate code generation

## Context and Problem Statement

Defining and evolving an API requires agreement among the involved parties and as such it is a source of clarification about the API objectives.
If this is done earlier, errors are avoided, misunderstanding reduced and parallelization among developers can be achieved.

## Considered Options

 * Code-first, manually implemented
 * API-first, with automation code generation

## Decision Outcome

Adopt an API-first approach and define the Pokedex API through the [OpenAPI specifications](https://www.openapis.org/).

Benefits:

* API can be modified freely and the low-level, mostly uninteristing code can be re-generated to adhere to the newer specifications. Low-level code is so unimportant that it is not even part of the code repository.
    * Code generation can be even customized in order to adhere to the company's policies or preferred frameworks/libraries
* well known among developer base and good support for the foreseeable future
* Service deployment can be performed earlier in order to integrate it earlier with the service's API user, even before the implementation has been completed.

The API definition is available at [src/main/resources/openapi.yml](../../src/main/resources/openapi.yml).
