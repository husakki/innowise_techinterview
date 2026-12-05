package com.innowise.prep.spring.exception;

/**
 * Unchecked Exception (erbt von RuntimeException).
 * Interview-Frage: Warum erben Business-Exceptions in Spring meist von RuntimeException?
 * Antwort: @Transactional führt standardmäßig NUR bei RuntimeException (und Error) ein Rollback aus!
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
