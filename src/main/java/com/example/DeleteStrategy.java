package com.example;

/**
 * directly delete chars
 */
public class DeleteStrategy implements ReplacementStrategy {
    @Override
    public String replaceConsecutiveChars(String input) {
        return removeConsecutiveChars(input, stringBuilder -> {});
    }

}
