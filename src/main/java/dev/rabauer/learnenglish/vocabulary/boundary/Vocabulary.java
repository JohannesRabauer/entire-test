package dev.rabauer.learnenglish.vocabulary.boundary;

import dev.rabauer.learnenglish.vocabulary.control.Catalog;
import dev.rabauer.learnenglish.vocabulary.entity.Word;
import org.springframework.stereotype.Component;

import java.util.List;

/// `list-words` and `get-word` boundary ops for the `vocabulary` BC.
@Component
public class Vocabulary {

    private final Catalog catalog;

    public Vocabulary(Catalog catalog) {
        this.catalog = catalog;
    }

    /// R1.1 — the full fixed catalog of German-English word pairs.
    public List<Word> listWords() {
        return catalog.words();
    }

    /// R2.1 — a single word pair by id. R2.2 — rejects an unknown id.
    public Word getWord(long id) {
        return catalog.word(id)
                .orElseThrow(() -> new UnknownWordException(id));
    }
}
