package io.github.George_Al3xander.cryptokit.alphabet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UkrainianAlphabetTest {

    private UkrainianAlphabet alphabet;

    @BeforeEach
    void setUp() {
        alphabet = new UkrainianAlphabet();
    }

    @Test
    void testSize() {
        assertEquals(33, alphabet.size(), "Ukrainian alphabet should have 33 letters");
    }

    @Test
    void testIndexOfExistingLetters() {
        assertEquals(0, alphabet.indexOf('А'));
        assertEquals(0, alphabet.indexOf('а'));
        assertEquals(32, alphabet.indexOf('Я'));
        assertEquals(32, alphabet.indexOf('я'));
        assertEquals(4, alphabet.indexOf('Ґ'));
        assertEquals(4, alphabet.indexOf('ґ'));
        assertEquals(7, alphabet.indexOf('Є'));
        assertEquals(7, alphabet.indexOf('є'));
        assertEquals(11, alphabet.indexOf('І'));
        assertEquals(11, alphabet.indexOf('і'));
        assertEquals(12, alphabet.indexOf('Ї'));
        assertEquals(12, alphabet.indexOf('ї'));
    }

    @Test
    void testIndexOfNonExistingLetter() {
        assertEquals(-1, alphabet.indexOf('A'));
        assertEquals(-1, alphabet.indexOf('!'));
        assertEquals(-1, alphabet.indexOf('1'));
    }

    @Test
    void testGetValidIndex() {
        assertEquals('А', alphabet.get(0));
        assertEquals('Я', alphabet.get(32));
    }

    @Test
    void testGetInvalidIndex() {
        assertThrows(StringIndexOutOfBoundsException.class, () -> alphabet.get(-1));
        assertThrows(StringIndexOutOfBoundsException.class, () -> alphabet.get(33));
    }

    @Test
    void testContains() {
        assertTrue(alphabet.contains('А'));
        assertTrue(alphabet.contains('я'));
        assertTrue(alphabet.contains('Ґ'));
        assertTrue(alphabet.contains('ґ'));
        assertFalse(alphabet.contains('A'));
        assertFalse(alphabet.contains('!'));
        assertFalse(alphabet.contains('1'));
    }
}