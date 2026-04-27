package io.github.George_Al3xander.cryptokit.cipher;

import io.github.George_Al3xander.cryptokit.alphabet.Alphabet;
import io.github.George_Al3xander.cryptokit.alphabet.LatinAlphabet;
import io.github.George_Al3xander.cryptokit.alphabet.UkrainianAlphabet;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class VigenereCipherTest {

    Cipher cipher;
    Alphabet alphabet;
    String secretKey = "SECRETKEY";

    @Nested
    public class Latin {

        @BeforeEach
        public void setup() {
            alphabet = new LatinAlphabet();
            cipher = new VigenereCipher(alphabet, secretKey);
        }

        @AfterEach
        public void teardown() {
            cipher = null;
        }

        @ParameterizedTest
        @CsvSource({
                "HELLO",
                "JAVA",
                "WORLD",
                "POLYBIUS",
                "TEST",
                "CODE",
                "ABC",
                "ZOO",
                "QUIZ",
                "JAZZ",
                "JAZZ_D"
        })
        public void shouldCipherWord(String plainText) {
            String encrypted = cipher.encrypt(plainText);

            assertNotNull(encrypted);
            assertEquals(plainText, cipher.decrypt(encrypted));
        }

        @ParameterizedTest
        @CsvSource({
                "HELLO WORLD",
                "JAVA CODE",
                "TEST CASE",
                "HELLO_JAVA",
                "CODE TEST",
                "ABC XYZ"
        })
        public void shouldCipherSentence(String plainText) {
            String encrypted = cipher.encrypt(plainText);

            assertNotNull(encrypted);
            assertEquals(plainText, cipher.decrypt(encrypted));
        }
    }

    @Nested
    public class Ukrainian {

        @BeforeEach
        public void setup() {
            alphabet = new UkrainianAlphabet();
            cipher = new VigenereCipher(alphabet, secretKey);
        }

        @AfterEach
        public void teardown() {
            cipher = null;
        }

        @ParameterizedTest
        @CsvSource({
                "ПРИВІТ",
                "КОД",
                "ТЕСТ",
                "СЛОВО",
                "АБВ",
                "ЇЖАК",
                "ЄНОТ",
                "ҐРУНТ",
                "ЛЮДИНА",
                "МОВА"
        })
        public void shouldCipherWord(String plainText) {
            String encrypted = cipher.encrypt(plainText);

            assertNotNull(encrypted);
            assertEquals(plainText, cipher.decrypt(encrypted));
        }

        @ParameterizedTest
        @CsvSource({
                "ПРИВІТ СВІТ",
                "ТЕСТ КОД",
                "СЛОВО ТЕСТ",
                "АБВ ГДЕ",
                "ПРИВІТ_КОД",
                "ЦЕ ПЕРЕВІРКА",
                "ШИФР ПОЛІБІЯ"
        })
        public void shouldCipherSentence(String plainText) {
            String encrypted = cipher.encrypt(plainText);

            assertNotNull(encrypted);
            assertEquals(plainText, cipher.decrypt(encrypted));
        }
    }
}