package dev.rabauer.learnenglish.vocabulary;

import dev.rabauer.learnenglish.vocabulary.boundary.UnknownWordException;
import dev.rabauer.learnenglish.vocabulary.boundary.Vocabulary;
import dev.rabauer.learnenglish.vocabulary.control.Catalog;
import dev.rabauer.learnenglish.vocabulary.entity.Word;
import org.flywaydb.core.Flyway;
import org.jooq.DSLContext;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jooq.test.autoconfigure.JooqTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@JooqTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
class VocabularyTest {

    @Container
    @ServiceConnection
    static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:17-alpine");

    @Autowired
    DSLContext dsl;

    @BeforeAll
    static void migrate() {
        Flyway.configure()
                .dataSource(POSTGRES.getJdbcUrl(), POSTGRES.getUsername(), POSTGRES.getPassword())
                .load()
                .migrate();
    }

    private Vocabulary vocabulary() {
        return new Vocabulary(new Catalog(dsl));
    }

    @Test
    void r1_1_listsTheFullCuratedCatalog() {
        List<Word> words = vocabulary().listWords();

        assertThat(words).isNotEmpty();
        assertThat(words).extracting(Word::german).contains("Hallo");
        assertThat(words).extracting(Word::english).contains("Hello");
    }

    @Test
    void r2_1_returnsTheWordForAKnownId() {
        long helloId = vocabulary().listWords().stream()
                .filter(word -> word.german().equals("Hallo"))
                .findFirst()
                .orElseThrow()
                .id();

        Word word = vocabulary().getWord(helloId);

        assertThat(word.german()).isEqualTo("Hallo");
        assertThat(word.english()).isEqualTo("Hello");
    }

    @Test
    void r2_2_rejectsAnUnknownId() {
        assertThatThrownBy(() -> vocabulary().getWord(-1))
                .isInstanceOf(UnknownWordException.class);
    }
}
