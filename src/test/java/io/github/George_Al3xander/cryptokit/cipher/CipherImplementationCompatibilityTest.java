package io.github.George_Al3xander.cryptokit.cipher;

import io.github.George_Al3xander.cryptokit.alphabet.Alphabet;
import io.github.George_Al3xander.cryptokit.alphabet.LatinAlphabet;
import io.github.George_Al3xander.cryptokit.alphabet.UkrainianAlphabet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CipherImplementationCompatibilityTest {

    List<Cipher> ciphers;

    @Nested
    public class Latin {

        @BeforeEach
        public void setup() {
            ciphers = genCiphers(new LatinAlphabet());
        }

        @ParameterizedTest
        @ValueSource(strings = {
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
                "JAZZ_D",
                "HELLO WORLD",
                "JAVA CODE",
                "TEST CASE",
                "HELLO_JAVA",
                "CODE TEST",
                "ABC XYZ"
        })
        public void shouldCipherWord(String plainText) {
            assertCipherWorks(plainText);
        }
    }

    @Nested
    public class Ukrainian {

        @BeforeEach
        public void setup() {
            ciphers = genCiphers(new UkrainianAlphabet());
        }

        @ParameterizedTest
        @ValueSource(strings = {
                "ПРИВІТ",
                "КОД",
                "ТЕСТ",
                "СЛОВО",
                "АБВ",
                "ЇЖАК",
                "ЄНОТ",
                "ҐРУНТ",
                "ЛЮДИНА",
                "МОВА",
                "ПРИВІТ СВІТ",
                "ТЕСТ КОД",
                "СЛОВО ТЕСТ",
                "АБВ ГДЕ",
                "ПРИВІТ_КОД",
                "ЦЕ ПЕРЕВІРКА",
                "ШИФР ПОЛІБІЯ"
        })
        public void shouldCipherWord(String plainText) {
            assertCipherWorks(plainText);
        }
    }

    private void assertCipherWorks(String plainText) {
        for (Cipher cipher : ciphers) {
            String encrypted = cipher.encrypt(plainText);

            assertNotNull(encrypted);
            assertEquals(
                    plainText,
                    cipher.decrypt(encrypted),
                    "Failed for cipher: " + cipher.getClass().getSimpleName()
            );
        }
    }

    private List<Cipher> genCiphers(Alphabet alphabet) {
        return List.of(
                new CaesarCipher(alphabet),
                new PolybiusLettersCipher(alphabet),
                new VigenereCipher(alphabet, "SECRETKEY")
        );
    }
}