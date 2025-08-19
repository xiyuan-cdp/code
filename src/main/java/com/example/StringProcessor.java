package com.example;

public class StringProcessor {
    public static String process(String inputs, ReplacementStrategy strategy) {
        return strategy.replaceConsecutiveChars(inputs);
    }
}