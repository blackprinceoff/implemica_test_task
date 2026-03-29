package com.implemica.tasks;

import java.math.BigInteger;

/**
 * Task 3: Find the sum of digits in 100! (100 factorial).
 * Expected answer: 648
 */
public class Task3FactorialDigitSum {

    public static void main(String[] args) {
        // Compute 100!
        BigInteger factorial = BigInteger.ONE;
        for (int i = 2; i <= 100; i++) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
        }

        // Sum all digits
        int sum = 0;
        for (char c : factorial.toString().toCharArray()) {
            sum += c - '0';
        }

        System.out.println("Sum of digits in 100! = " + sum);
    }
}