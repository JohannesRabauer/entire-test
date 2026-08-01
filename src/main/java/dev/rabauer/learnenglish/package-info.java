/// # Learn English
/// > Help a German-speaking learner acquire English vocabulary through spaced, self-assessed
/// > flashcard drills.
///
/// ## Components
/// - `drill` may call `vocabulary` and `progress`; neither `vocabulary` nor `progress` may call
///   `drill` or each other.
///
/// ## Ubiquitous language
/// - Word — a German term paired with its English translation, from the fixed curated catalog.
///   Owned by `vocabulary`.
/// - Direction — which way a word is drilled: German→English or English→German.
/// - Review item — a learner's per-(word, direction) Leitner-box mastery state and due date.
///   Owned by `progress`.
/// - Learner — the authenticated principal a review item and drill session belong to; identity is
///   supplied externally (Keycloak), not owned by any BC in this system.
///
/// ## Decisions
/// - D1 — Review scheduling uses 5 Leitner boxes with 1/3/7/14/30-day intervals. _(why: simple,
///   well-understood algorithm with enough granularity for early learning stages; rejected:
///   fixed-interval-no-boxes, full SM-2)_
/// - D2 — A drill session returns at most 20 due/new items, and at most 5 never-seen words are
///   introduced per learner per day. _(why: keep sessions bounded and avoid overwhelming a
///   learner with the whole catalog at once; rejected: uncapped sessions, immediate
///   full-catalog exposure)_
/// - D3 — Learner identity is supplied by Keycloak (OIDC); this system owns no learner-account or
///   registration BC. _(why: avoid building and securing first-party auth; rejected: a
///   first-party `learner-account` BC)_
/// - D4 — The application and Keycloak are built and run via a single docker-compose file.
///   _(why: one-command local/dev environment; rejected: separate deploy pipelines per
///   component)_
///
/// ## Stack
/// - Vaadin + jOOQ (via the `aiup-vaadin-jooq` skills) · base package `dev.rabauer.learnenglish`
package dev.rabauer.learnenglish;
