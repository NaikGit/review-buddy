# ADR-0001: Modular monolith on a single PostgreSQL database

- **Status:** Accepted
- **Date:** 2026-12-27

## Context
Review Buddy is an MVP built by a small team, with modest expected load. Its capabilities (users, products, reviews, summaries) are related but should stay independently understandable and changeable.

## Decision
- Build one deployable Spring Boot application, split into business modules (`users`, `products`, and later `reviews`, `summaries`) and checked by Spring Modulith (`ModularityTests` runs `ApplicationModules.verify()`).
- Each module exposes a facade (`UsersAPI`, `ProductsAPI`) plus types marked `@NamedInterface("<module>-public-api")`. Everything else is internal.
- All modules share one PostgreSQL database. Each table is **owned and written by exactly one module**. Other modules refer to its rows by ID (e.g. `products.created_by` is a `Long`, not a JPA relation to `UserEntity`).
- Foreign keys across module-owned tables (e.g. `products.created_by references users(id)`) are allowed.

## Consequences
- Simple to deploy, test and operate; transactions are local; there's no distributed-system failure handling.
- Boundary violations fail the build rather than creeping in.
- Cross-module foreign keys give referential integrity, but they couple the schemas: splitting a module into its own service or database later would need a migration to drop them.
- Reading data across modules goes through facades, never another module's repository.
