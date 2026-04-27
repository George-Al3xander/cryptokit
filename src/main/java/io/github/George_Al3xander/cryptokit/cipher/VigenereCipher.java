package io.github.George_Al3xander.cryptokit.cipher;

import io.github.George_Al3xander.cryptokit.alphabet.Alphabet;

import java.util.function.BiFunction;

public class VigenereCipher implements Cipher {
    private final Alphabet alphabet;
    private final String secretKey;

    public VigenereCipher(Alphabet alphabet, String secretKey) {
        this.alphabet = alphabet;
        this.secretKey = secretKey;
    }

    @Override
    public String encrypt(String text) {
        return processText(text, Integer::sum);
    }

    @Override
    public String decrypt(String text) {
        return processText(
                text,
                (textCharAlphabetIndex, secretKeyAlphabetIndex)
                        -> textCharAlphabetIndex - secretKeyAlphabetIndex + alphabet.size());
    }


    private String processText(String text, BiFunction<Integer, Integer, Integer> textHandler) {
        int outputLength = text.length();

        String adjustedSecretKey = adjustSecretKey(outputLength);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < outputLength; i++) {
            char textChar = text.charAt(i);
            char secretKeyChar = adjustedSecretKey.charAt(i);

            int textCharAlphabetIndex = alphabet.indexOf(textChar);
            int secretKeyAlphabetIndex = alphabet.indexOf(secretKeyChar);

            if (textCharAlphabetIndex >= 0 && secretKeyAlphabetIndex >= 0) {

                int encryptedCharIndex = Math.floorMod(
                        textHandler.apply(textCharAlphabetIndex, secretKeyAlphabetIndex),
                        alphabet.size()
                );

                sb.append(alphabet.get(encryptedCharIndex));

            } else {
                sb.append(text.charAt(i));
            }
        }

        return sb.toString();
    }

    private String adjustSecretKey(int messageSize) {

        if (messageSize < secretKey.length()) {
            return secretKey.substring(0, messageSize);
        }

        StringBuilder builder = new StringBuilder(messageSize + secretKey.length() - 1);
        while (builder.length() < messageSize) {
            builder.append(secretKey);
        }
        builder.setLength(messageSize);

        return builder.toString();
    }
}
