package io.github.George_Al3xander.utils;

public class NumbersUtil {
    public static int[] getClosestFactors(int n) {
        int rows = (int) Math.sqrt(n);
        int cols = rows;

        if (rows * cols < n) {
            cols++;
        }

        if (rows * cols < n) {
            rows++;
        }

        return new int[]{rows, cols};
    }
}
