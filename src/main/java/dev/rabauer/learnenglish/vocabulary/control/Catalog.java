package dev.rabauer.learnenglish.vocabulary.control;

import dev.rabauer.learnenglish.vocabulary.entity.Word;
import org.jooq.DSLContext;
import org.jooq.Records;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

import static dev.rabauer.learnenglish.jooq.tables.Word.WORD;

@Component
public class Catalog {

    private final DSLContext dsl;

    public Catalog(DSLContext dsl) {
        this.dsl = dsl;
    }

    public List<Word> words() {
        return dsl.select(WORD.ID, WORD.GERMAN, WORD.ENGLISH)
                .from(WORD)
                .orderBy(WORD.ID)
                .fetch(Records.mapping(Word::new));
    }

    public Optional<Word> word(long id) {
        return dsl.select(WORD.ID, WORD.GERMAN, WORD.ENGLISH)
                .from(WORD)
                .where(WORD.ID.eq(id))
                .fetchOptional(Records.mapping(Word::new));
    }
}
