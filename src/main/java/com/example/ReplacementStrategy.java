package com.example;

/**
 * replace chars Strategy
 */
public interface ReplacementStrategy {
    /**
     * remove chars function
     * @param input input chars
     * @return returns a string without three consecutive repeating letters
     */
    String replaceConsecutiveChars(String input);
}
