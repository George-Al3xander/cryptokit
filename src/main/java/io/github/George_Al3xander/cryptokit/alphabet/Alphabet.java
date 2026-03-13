package io.github.George_Al3xander.cryptokit.alphabet;

public interface Alphabet {
    boolean contains(char c);

    int indexOf(char c);

    char get(int index);

    int size();
}