package com.example;

import java.util.Objects;

/**
 * directly delete chars
 */
public class DeleteStrategy implements ReplacementStrategy {
    @Override
    public String replaceConsecutiveChars(String input) {
        Objects.requireNonNull(input);
        //Program exit, length less than three, ends directly
        if (input.length() < 3) {
            return input;
        }
        char[] charArray = input.toCharArray();
        char slow = 0;//slow point
        char fast = 1;//fast point
        StringBuilder builder = new StringBuilder(); //output
        while (slow <= fast && fast < charArray.length) {
            if (charArray[slow] == charArray[fast]) {
                fast++;
            } else {
                if (fast - slow < 3) {
                    builder.append(input, slow, fast);
                }
                slow = fast;
            }

        }
        //Processing the last string
        if (fast - slow < 3) {
            builder.append(input, slow, fast);
        }

        //Recursive exit, ending with the same length
        if (input.length() == builder.length()) {
            return input;
        }

        return replaceConsecutiveChars(builder.toString());
    }

    public static void main(String[] args) {
        System.out.println(new DeleteStrategy().replaceConsecutiveChars("ab"));
    }
}
