/// # Drill
/// > Run a self-assessed vocabulary flashcard drill session for a learner, sourcing content from
/// > `vocabulary` and pacing from `progress`.
///
/// ## Boundary
/// - `start-session` — return a learner's next batch of flashcard items to drill
/// - `submit-self-assessment` — record a learner's self-assessed correct/incorrect answer for a
///   drilled item
///
/// ## Requirements
/// ### R1: Start a session
/// - R1.1 — When a learner starts a drill session, the BC shall return a batch of flashcard
///   items, each carrying the German term, the English term, and the direction to be drilled.
/// - R1.2 — If a learner has no due or new items, then the BC shall return an empty batch.
///
/// ### R2: Submit a self-assessment
/// - R2.1 — When a learner submits a self-assessment for a (word, direction) pair, the BC shall
///   record it as correct or incorrect for that learner's review schedule.
///
/// ## Entities
/// - FlashcardItem
///
/// ## Out of scope
/// - Session pause/resume or multi-device session continuity
/// - Timing, streaks, or gamification
/// - Non-flashcard drill modes (multiple choice, typed translation)
package dev.rabauer.learnenglish.drill;
