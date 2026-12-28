# ADR-0003: Generate AI Summaries asynchronously, and let them fail without breaking pages

- **Status:** Proposed
- **Date:** 2026-12-27

## Context
Each Product gets an AI-generated Summary of its Reviews (OpenAI, via Spring AI). LLM calls are slow, can fail, and cost money. A Summary is useful but not essential for viewing a Product or submitting a Review. The JDBC event publication registry is already set up (`spring.modulith.events.*`, republish on restart).

## Decision
- A `summaries` module owns a `product_summaries` table and is the only module that calls the LLM.
- `reviews` publishes a `ReviewSubmitted` event. `summaries` handles it in an `@ApplicationModuleListener`, which runs asynchronously in its own transaction after the review commits.
- Failed or outstanding events are retried through the event publication registry. Retries for the LLM call itself are owned by the summary service (`spring.ai.retry.max-attempts=1`).
- Pages show "Summary not available yet" when there is no Summary. A failed LLM call never fails a request.

## Consequences
- Submitting a Review stays fast and doesn't depend on the LLM provider being up.
- A Summary may lag behind the latest Reviews (eventual consistency).
- These questions need answers before implementation: the minimum number of Reviews before summarising, whether to regenerate on every Review or debounce, and what happens when Reviews are edited or deleted.
- The OpenAI API key is the only secret this adds; it's supplied through `OPENAI_API_KEY`.
