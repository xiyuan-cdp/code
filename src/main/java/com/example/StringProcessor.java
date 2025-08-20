package com.example;

public class StringProcessor {
    /**
     * @param inputs   chars
     * @param strategy diff strategy
     * @return chars result
     */
    public static String process(String inputs, ReplacementStrategy strategy) {
        if (!isLowercase(inputs)) {
            throw new IllegalArgumentException("Input string must be in uppercase");
        }
        return strategy.removeConsecutiveChars(inputs);
    }

    /**
     * verify that the string contains only a-z lowercase letters
     */
    public static boolean isLowercase(String input) {
        return input != null && input.matches("[a-z]*$");
    }

    public static void main(String[] args) {
        ReplacementStrategy strategy = new DeleteStrategy();
        System.out.println(StringProcessor.process("aabccccbbadddd", strategy));

    }
}