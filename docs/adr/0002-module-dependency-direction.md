# ADR-0002: Module dependency direction and where review data is shown

- **Status:** Proposed
- **Date:** 2026-12-27

## Context
The PRD's core flow is: a Maker submits a Product, Reviewers leave Reviews, and a Summary is generated. Spring Modulith rejects dependency cycles between modules. The product listing currently shows a hard-coded star rating (`ProductSummaryDto.STATIC_RATING = 4`). If that value comes from Reviews while the `products` module renders the page, `products` and `reviews` would depend on each other.

## Decision
Modules depend in one direction only:

```
summaries → reviews → products → users
                  ↘           ↘
                    users       shared
```

- `reviews` checks that a Product exists through `ProductsAPI`, and that the Reviewer exists through `UsersAPI`.
- `products` never depends on `reviews`.
- **Proposed:** remove the placeholder star rating. The PRD defines a Review as "Liked / Could improve", with no numeric score. If the listing later needs review data (e.g. a review count), `reviews` publishes a `ReviewSubmitted` event and `products` keeps a denormalised `review_count` column.

## Alternatives considered
- **Compose pages in a web layer that calls both `ProductsAPI` and `ReviewsAPI`:** this avoids the cycle without duplicating data, but splits one page's rendering across modules.
- **Allow `products → reviews`:** this blocks `reviews` from checking Products, so it was rejected.

## Open questions
- Is a numeric rating part of the MVP at all? (See the PRD's open questions.)
