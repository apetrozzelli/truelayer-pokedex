# Use a Spring Boot as framework

## Context and Problem Statement

Creating a REST API can be as easy as listening on http requests and replying as expected but most frequently an server implementations is required to add more features as time goes by.
As a developer you can choose to go your own route and let the software grow with the requirements or start with a well-established framework like Spring, Quarkus or Micronaut and avoid reinventing the wheel or require a re-write of the service.

## Considered Options

No framework at all or Spring.

## Decision Outcome

Chosen option: "Spring (Boot)", because:

* faster project setup
* feature rich eco-system
* software security and vulnerability concerns continuously monitored and publicly available: https://spring.io/security
* well known among developer base and good support for the foreseeable future
* good performance level
* even higher performance both in start-up time and latency and throughput level if required, e.g.
    * [GraalVM Native Images](https://docs.spring.io/spring-boot/reference/packaging/native-image/index.html) 
    * [CRaC (Coordinated Restore at Checkpoint)](https://docs.spring.io/spring-boot/reference/packaging/checkpoint-restore.html)
* good developer experience
