package com.example;

import java.util.Objects;

/**
 * use the front char replace the consecutive chars
 */
public class FrontCharStrategy implements ReplacementStrategy {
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
                } else {
// Greater than or equal to three, at this time you need to replace it with the letter before slow
                    if (slow - 1 >= 0)
                        builder.append(charArray[slow - 1]);
                }
                slow = fast;
            }

        }
        //Processing the last string
        if (fast - slow < 3) {
            builder.append(input, slow, fast);
        } else {
            if (slow - 1 >= 0)
                builder.append(charArray[slow - 1]);
        }

        //Recursive exit, ending with the same length
        if (input.length() == builder.length()) {
            return input;
        }

        return replaceConsecutiveChars(builder.toString());
    }
}

