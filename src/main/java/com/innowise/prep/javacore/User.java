package com.innowise.prep.javacore;

import java.util.Locale;
import java.util.Objects;

/**
 * Übung 1.1: equals(), hashCode() und HashMap-Vertrag.
 *
 * Kontext aus plan_kurz.md:
 * - Was ist der Unterschied zwischen == und equals()?
 * - Warum braucht HashMap sowohl hashCode() als auch equals()?
 * - Was passiert, wenn zwei gleiche Objekte unterschiedliche HashCodes liefern?
 *
 * Fachliche Regel für diese Klasse:
 * Zwei User gelten als gleich, wenn ihre normalisierte E-Mail-Adresse (kleingeschrieben, getrimmt)
 * übereinstimmt. Der Display-Name darf sich ändern, ohne die Identität zu verändern.
 */
public final class User {

    private final Long id;
    private final String name;
    private final String email;

    public User(Long id, String name, String email) {
        this.id = Objects.requireNonNull(id, "id darf nicht null sein");
        this.name = Objects.requireNonNull(name, "name darf nicht null sein").trim();
        this.email = normalizeEmail(Objects.requireNonNull(email, "email darf nicht null sein"));
    }

    private static String normalizeEmail(String rawEmail) {
        return rawEmail.trim().toLowerCase(Locale.ROOT);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    /**
     * TODO (Aufgabe 1.1a): Implementiere equals() korrekt!
     * Anforderungen:
     * 1. Referenzgleichheit (this == o) -> true
     * 2. Typprüfung (Java 21 Pattern Matching: if (!(o instanceof User other)) return false;)
     * 3. Vergleich anhand des fachlichen Schlüssels 'email' (bereits normalisiert).
     */
    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("TODO (Aufgabe 1.1a): equals() anhand von email implementieren");
    }

    /**
     * TODO (Aufgabe 1.1b): Implementiere hashCode() konsistent zu equals()!
     * Merksatz fürs Interview:
     * Wenn a.equals(b) == true, MUSS a.hashCode() == b.hashCode() gelten.
     * Sonst findet HashMap/HashSet den Eintrag im falschen Bucket nicht wieder!
     */
    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("TODO (Aufgabe 1.1b): hashCode() anhand von email implementieren");
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}
