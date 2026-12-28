# Glossary

Terms used in code, issues and docs for Review Buddy. Use these words; avoid the synonyms listed.

| Term | Definition | Avoid | Code |
|---|---|---|---|
| **User** | Anyone with a Review Buddy account. A user can be both a Maker and a Reviewer. | Account, member | `users` module, `UserEntity` |
| **Maker** | A User acting as the submitter of a Product. | Owner, author, creator | `products.created_by` |
| **Reviewer** | A User acting as the author of a Review. | Commenter, critic | — (not built yet) |
| **Product** | Something a Maker submits for public feedback: name, tagline, description, Category, optional image. Publicly visible. | Project, app, listing | `products` module, `ProductEntity` |
| **Category** | A fixed grouping a Product belongs to, identified in URLs by its slug (e.g. `developer-tools`). | Tag, topic | `CategoryEntity` |
| **Review** | Structured feedback on one Product by one Reviewer, in two parts: **Liked** (what worked) and **Could improve** (what could be better). | Comment, rating, feedback post | — (not built yet) |
| **Summary** | AI-generated digest of all Reviews of one Product, so the Maker can see overall feedback at a glance. | AI review, digest | — (not built yet) |

## Open terms
- **Rating**: the listing page shows a placeholder star rating, but the PRD defines no numeric score in a Review. Undecided; see [ADR-0002](docs/adr/0002-module-dependency-direction.md).
