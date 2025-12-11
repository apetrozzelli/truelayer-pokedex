# Performance: use virtual threads

## Context and Problem Statement

The easiest way of implementing the Pokedex APIs is to execute the back-end REST requests in the same threads which get's executed when an incomining REST API enter the server.
Since Spring Boot uses as default policy the one-system-thread-per-request approach and since system's threads are a limited and expensive resource, an alternative implementation is required in order to offer a better performance/cost ratio.

## Considered Options

 * Manually implemented delegation to [virtual-threads](https://openjdk.org/jeps/444)
 * Use Spring's built-in support to virtual-threads
 * change the implementation to adopt a [reactive-oriented architecture](https://projectreactor.io/).

## Decision Outcome

Adopt Spring Boot integration since:

* it is easily configurable
* it has limited impact to the already implemented code
