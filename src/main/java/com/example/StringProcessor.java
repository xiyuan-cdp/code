package com.example;

public class StringProcessor {
    /**
     * @param inputs chars
     * @param strategy diff strategy
     * @return chars result
     */
    public static String process(String inputs, ReplacementStrategy strategy) {
        return strategy.replaceConsecutiveChars(inputs);
    }
}