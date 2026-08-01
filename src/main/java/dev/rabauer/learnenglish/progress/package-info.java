/// # Progress
/// > Track each learner's per-(word, direction) Leitner-box mastery and decide what's due for
/// > review.
///
/// ## Boundary
/// - `record-answer` — record a learner's self-assessed correct/incorrect answer for a
///   (word, direction) pair
/// - `list-due-items` — return the next batch of (word, direction) pairs a learner should drill
///
/// ## Requirements
/// ### R1: Record an answer
/// - R1.1 — When a learner submits a self-assessed answer for a (word, direction) pair with an
///   existing review item, the BC shall update that item's box and due date based on whether the
///   answer was correct or incorrect.
/// - R1.2 — When a learner submits a self-assessed answer for a (word, direction) pair with no
///   existing review item, the BC shall create a review item for it at box 1 before applying the
///   answer.
/// - R1.3 — When a correct answer is recorded for a review item below the maximum box, the BC
///   shall advance it one box and set its due date to now plus the new box's interval.
/// - R1.4 — While a review item is at the maximum box, when a correct answer is recorded, the BC
///   shall keep it at the maximum box and set its due date to now plus the maximum box's
///   interval.
/// - R1.5 — When an incorrect answer is recorded for a review item, the BC shall reset it to box
///   1 and set its due date to immediately due.
///
/// ### R2: List due items
/// - R2.1 — When due items are requested for a learner, the BC shall return that learner's review
///   items whose due date has passed, ordered oldest-due first, up to the session limit.
///   _(why: keeps a drill session bounded)_
/// - R2.2 — Where fewer than the session limit due items exist for a learner, the BC shall fill
///   the remaining slots with not-yet-introduced (word, direction) pairs drawn from the given
///   candidate word ids, up to the daily new-item introduction limit.
/// - R2.3 — If a learner has already reached the daily new-item introduction limit for the
///   current day, then the BC shall exclude not-yet-introduced pairs from the returned batch.
/// - R2.4 — The BC shall never return more than the session limit of (word, direction) pairs in
///   one call.
///
/// ## Entities
/// - ReviewItem
/// - Direction
///
/// ## Out of scope
/// - Choosing which (word, direction) candidates are offered to `list-due-items` — that is the
///   caller's job (e.g. `drill`, sourcing from `vocabulary`)
/// - Multiple concurrent scheduling algorithms
/// - Cross-device sync timing guarantees
package dev.rabauer.learnenglish.progress;
