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

public class CaesarCipherTest {
    Cipher cipher;
    Alphabet alphabet;

    @Nested
    public class Latin {

        @BeforeEach
        public void setup() {
            alphabet = new LatinAlphabet();
            cipher = new CaesarCipher(alphabet);
        }

        @AfterEach
        public void teardown() {
            cipher = null;
        }

        @ParameterizedTest
        @CsvSource({
                "HELLO,KHOOR,3",
                "WORLD,AXSZG,5",
                "JAVA,QFGE,10",
                "TEST,CFXY,7",
                "CAESAR,LDXJHY,11",
                "UNIT,XZOD,2",
                "OPENAI,TRJSFL,5",
                "DATA,IDYG,7"
        })
        public void shouldCipherWordWithRandomShift(String plainText, String cipherText, int shift) {
            cipher = new CaesarCipher(alphabet, shift);
            assertEquals(cipherText, cipher.encrypt(plainText));
            assertEquals(plainText, cipher.decrypt(cipherText));
        }

        @ParameterizedTest
        @CsvSource({
                "'Hello world!','Khoor zruog!',3",
                "'Java is fun.','Qfge sc pex.',10",
                "'This is a test.','Aopz pz f aolza.',7",
                "'Caesar cipher.','Ldxjhy mrobwj.',11",
                "'OpenAI makes AI fun.','TsjsFN qfock FN kzs.',5",
                "'Data science is amazing.','Ggfg jmfsljsh nx fdpjuzsl.',7",
                "'Learning Java is fun.','Vobkxwzq Qfge sx pex.',10",
                "'Unit testing works.','Xqpr xjyxmrq jvsnw.',4"
        })
        public void shouldCipherSentenceWithRandomShift(String plainText, String cipherText, int shift) {
            cipher = new CaesarCipher(alphabet, shift);
            assertEquals(cipherText, cipher.encrypt(plainText));
            assertEquals(plainText, cipher.decrypt(cipherText));
        }
    }

    @Nested
    public class Ukrainian {

        @BeforeEach
        public void setup() {
            alphabet = new UkrainianAlphabet();
            cipher = new CaesarCipher(alphabet);
        }

        @AfterEach
        public void teardown() {
            cipher = null;
        }

        @ParameterizedTest
        @CsvSource({
                "ПРИВІТ,ТУЛЕМХ,3",
                "СВІТ,ФЗЛЧ,3",
                "ДАНІ,ЖГРМ,3",
                "ТЕСТ,ХИФХ,4",
                "КОД,НРЖ,3"
        })
        public void shouldCipherWordWithRandomShift(String plainText, String cipherText, int shift) {
            cipher = new CaesarCipher(alphabet, shift);
            assertEquals(cipherText, cipher.encrypt(plainText));
            assertEquals(plainText, cipher.decrypt(cipherText));
        }

        @ParameterizedTest
        @CsvSource({
                "'Привіт світ!','Тулемх фзлч!',3",
                "'Це тест.','Щи хиуф.',4",
                "'Дані важливі.','Жгри егуомез.',3",
                "'Криптографія це цікаво.','Нулсчтхсжудлб щи лмндгеу.',3"
        })
        public void shouldCipherSentenceWithRandomShift(String plainText, String cipherText, int shift) {
            cipher = new CaesarCipher(alphabet, shift);
            assertEquals(cipherText, cipher.encrypt(plainText));
            assertEquals(plainText, cipher.decrypt(cipherText));
        }
    }
}