package com.example;

/**
 * use the front char replace the consecutive chars
 */
public class FrontCharStrategy implements ReplacementStrategy {
    @Override
    public String replaceConsecutiveChars(String input) {
        return removeConsecutiveChars(input, stringBuilder -> {
            if (stringBuilder.length() - 1 >= 0) {
                char c = stringBuilder.charAt(stringBuilder.length() - 1);
                stringBuilder.append(c);
            }
        });
    }
}

