# Performance: use a cache

## Context and Problem Statement

Since we are dealing with deterministic logic, requests with same parameters result in exact same responses. It is a waste, both in terms of e2e time and resources usage, to continuously repeating the exact same tasks especially considering that the service make use of external services which are rate-limited and do not offer any Service Level Agreement to depend upon.

## Considered Options

* application level cache, e.g. [Spring Boot Cache](https://docs.spring.io/spring-boot/reference/io/caching.html)
    * in-memory
    * distributed
* infrastructure level cache, e.g. [memcached](https://memcached.org/), [redis](https://redis.io/), ...

## Decision Outcome

Adopt Spring Boot integration since:

* it is easily configurable
    * since it support multiple back-ends, it offers immediate benefit even with a single instance service.
    * it is easy to move from the default in-memory cache to a distributed one like the ones mentioned above. See also [Spring - Configuring the Cache Storage](https://docs.spring.io/spring-framework/reference/integration/cache/store-configuration.html)
* it has limited impact to the already implemented code
