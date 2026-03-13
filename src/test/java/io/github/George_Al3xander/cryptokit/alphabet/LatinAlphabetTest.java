package io.github.George_Al3xander.cryptokit.alphabet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LatinAlphabetTest {

    private LatinAlphabet alphabet;

    @BeforeEach
    void setUp() {
        alphabet = new LatinAlphabet();
    }

    @Test
    void testSize() {
        assertEquals(26, alphabet.size(), "Latin alphabet should have 26 letters");
    }

    @Test
    void testIndexOfExistingLetters() {
        assertEquals(0, alphabet.indexOf('A'));
        assertEquals(0, alphabet.indexOf('a'));
        assertEquals(25, alphabet.indexOf('Z'));
        assertEquals(25, alphabet.indexOf('z'));
    }

    @Test
    void testIndexOfNonExistingLetter() {
        assertEquals(-1, alphabet.indexOf('!'));
        assertEquals(-1, alphabet.indexOf('1'));
    }

    @Test
    void testGetValidIndex() {
        assertEquals('A', alphabet.get(0));
        assertEquals('Z', alphabet.get(25));
    }

    @Test
    void testGetInvalidIndex() {
        assertThrows(StringIndexOutOfBoundsException.class, () -> alphabet.get(-1));
        assertThrows(StringIndexOutOfBoundsException.class, () -> alphabet.get(26));
    }

    @Test
    void testContains() {
        assertTrue(alphabet.contains('A'));
        assertTrue(alphabet.contains('z'));
        assertFalse(alphabet.contains('!'));
        assertFalse(alphabet.contains('1'));
    }
}