package com.epam.crm.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CredentialGeneratorTest {
    private CredentialGenerator generator;

    @BeforeEach
    void setUp() {
        generator = new CredentialGenerator();
    }

    @Test
    void generateUsername_noConflict_returnsBaseName() {
        Set<String> existing = new HashSet<>();
        String username = generator.generateUsername("John", "Smith", existing);
        assertEquals("John.Smith", username);
    }

    @Test
    void generateUsername_oneConflict_appendsSerial1() {
        Set<String> existing = new HashSet<>();
        existing.add("John.Smith");
        String username = generator.generateUsername("John", "Smith", existing);
        assertEquals("John.Smith1", username);
    }

    @Test
    void generateUsername_multipleConflicts_appendsCorrectSerial() {
        Set<String> existing = new HashSet<>();
        existing.add("John.Smith");
        existing.add("John.Smith1");
        existing.add("John.Smith2");
        String username = generator.generateUsername("John", "Smith", existing);
        assertEquals("John.Smith3", username);
    }

    @Test
    void generatePassword_hasCorrectLength() {
        String password = generator.generatePassword();
        assertEquals(10, password.length());
    }

    @Test
    void generatePassword_isAlphanumeric() {
        String password = generator.generatePassword();
        assertTrue(password.matches("[a-zA-Z0-9]+"));
    }

    @Test
    void generatePassword_isDifferentEachTime() {
        String p1 = generator.generatePassword();
        String p2 = generator.generatePassword();
        assertNotEquals(p1, p2);
    }
}
