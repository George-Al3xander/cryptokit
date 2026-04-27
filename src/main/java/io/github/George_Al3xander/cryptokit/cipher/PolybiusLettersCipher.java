package io.github.George_Al3xander.cryptokit.cipher;

import io.github.George_Al3xander.cryptokit.alphabet.Alphabet;
import io.github.George_Al3xander.utils.NumbersUtil;


public class PolybiusLettersCipher implements Cipher {
    private final Alphabet alphabet;
    private final int cipherColumns;

    public PolybiusLettersCipher(Alphabet alphabet) {
        this.alphabet = alphabet;

        int[] dimensions = NumbersUtil.getClosestFactors(alphabet.size());

        cipherColumns = dimensions[0];
    }

    @Override
    public String encrypt(String text) {
        StringBuilder sb = new StringBuilder();

        for (char c : text.toCharArray()) {
            int index = alphabet.indexOf(c);

            if (index >= 0) {
                int row = index / cipherColumns;
                int column = index % cipherColumns;

                sb.append(alphabet.get(row));
                sb.append(alphabet.get(column));
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }

    @Override
    public String decrypt(String text) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < text.length(); ) {
            char first = text.charAt(i);

            if (alphabet.indexOf(first) < 0) {
                sb.append(first);
                i++;
                continue;
            }

            if (i + 1 >= text.length()) break;

            char second = text.charAt(i + 1);

            int row = alphabet.indexOf(first);
            int column = alphabet.indexOf(second);

            if (row >= 0 && column >= 0) {
                int index = row * cipherColumns + column;
                if (index < alphabet.size()) {
                    sb.append(alphabet.get(index));
                }
            }

            i += 2;
        }

        return sb.toString();
    }
}
