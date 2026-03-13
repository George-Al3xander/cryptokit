package io.github.George_Al3xander.cryptokit.alphabet;

public class UkrainianAlphabet implements Alphabet {
    private static final String LETTERS =
            "АБВГҐДЕЄЖЗИІЇЙКЛМНОПРСТУФХЦЧШЩЬЮЯ";

    @Override
    public int size() {
        return LETTERS.length();
    }

    @Override
    public int indexOf(char c) {
        return LETTERS.indexOf(Character.toUpperCase(c));
    }

    @Override
    public char get(int index) {
        return LETTERS.charAt(index);
    }

    @Override
    public boolean contains(char c) {
        return LETTERS.indexOf(Character.toUpperCase(c)) >= 0;
    }
}