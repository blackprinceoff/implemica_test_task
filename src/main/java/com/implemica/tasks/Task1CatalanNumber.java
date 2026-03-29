package com.implemica.tasks;

import java.math.BigInteger;
import java.util.Scanner;

/**
 * Task 1: Count valid parentheses expressions with N opening and N closing brackets.
 * Solution: N-th Catalan number C(n) = C(2n, n) / (n + 1)
 */
public class Task1CatalanNumber {

    /**
     * Calculates N-th Catalan number using binomial coefficient.
     * C(n) = C(2n, n) / (n + 1)
     */
    public static BigInteger catalanNumber(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("N must be non-negative");
        }

        // Compute binomial coefficient C(2n, n)
        BigInteger binomial = BigInteger.ONE;
        for (int i = 0; i < n; i++) {
            binomial = binomial.multiply(BigInteger.valueOf(2L * n - i));
            binomial = binomial.divide(BigInteger.valueOf(i + 1));
        }

        return binomial.divide(BigInteger.valueOf(n + 1));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = scanner.nextInt();
        System.out.println(catalanNumber(n));
        scanner.close();
    }
}