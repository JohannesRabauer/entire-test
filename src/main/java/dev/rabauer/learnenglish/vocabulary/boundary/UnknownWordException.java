package dev.rabauer.learnenglish.vocabulary.boundary;

public class UnknownWordException extends RuntimeException {

    public UnknownWordException(long wordId) {
        super("No word with id " + wordId);
    }
}
