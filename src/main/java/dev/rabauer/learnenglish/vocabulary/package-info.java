/// # Vocabulary
/// > Own and expose the fixed curated catalog of German-English word pairs.
///
/// ## Boundary
/// - `list-words` — return every word pair in the curated catalog
/// - `get-word` — return a single word pair by its id
///
/// ## Requirements
/// ### R1: List the catalog
/// - R1.1 — The BC shall provide the full fixed catalog of German-English word pairs, each
///   identified by a stable word id.
///
/// ### R2: Get a word
/// - R2.1 — When a word id from the catalog is requested, the BC shall return that word pair's
///   German term and English term.
/// - R2.2 — If a requested word id does not exist in the catalog, then the BC shall reject the
///   request.
///
/// ## Entities
/// - Word
///
/// ## Out of scope
/// - Adding, editing, or removing words
/// - Word categories, tags, or difficulty levels
/// - Per-learner custom vocabulary
package dev.rabauer.learnenglish.vocabulary;
