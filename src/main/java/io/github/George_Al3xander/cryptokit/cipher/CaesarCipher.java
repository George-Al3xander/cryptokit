package io.github.George_Al3xander.cryptokit.cipher;

import io.github.George_Al3xander.cryptokit.alphabet.Alphabet;

public class CaesarCipher implements Cipher {
    private final Alphabet alphabet;
    private final int shift;

    public CaesarCipher(Alphabet alphabet, int shift) {
        this.alphabet = alphabet;
        this.shift = shift;
    }

    public CaesarCipher(Alphabet alphabet) {
        this(alphabet, 3);
    }

    @Override
    public String encrypt(String text) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {

            if (!alphabet.contains(c)) {
                result.append(c);
                continue;
            }

            int index = alphabet.indexOf(c);
            int newIndex = (index + shift) % alphabet.size();

            result.append(alphabet.get(newIndex));
        }

        return result.toString();
    }

    @Override
    public String decrypt(String text) {
        return new CaesarCipher(alphabet, alphabet.size() - shift)
                .encrypt(text);
    }
}
