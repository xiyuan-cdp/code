package com.example;

import java.util.Objects;
import java.util.function.Consumer;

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

    /**
     * base algorithm Additional operations can be operated directly consumer
     * @param input chars
     * @param consumer Additional operations
     * @return returns a string without three consecutive repeating letters
     */
    default String removeConsecutiveChars(String input, Consumer<StringBuilder> consumer) {
        Objects.requireNonNull(input);
        //Program exit, length less than three, ends directly
        if (input.length() < 3) {
            return input;
        }
        char[] charArray = input.toCharArray();
        int slow = 0;//slow point
        int fast = 1;//fast point
        StringBuilder builder = new StringBuilder(); //output
        while (slow <= fast && fast < charArray.length) {
            if (charArray[slow] == charArray[fast]) {
                fast++;
            } else {
                if (fast - slow < 3) {
                    builder.append(input, slow, fast);
                } else {
// Greater than or equal to three, at this time you need to replace it with the letter before slow
                    consumer.accept(builder);
                }
                slow = fast;
            }

        }
        //Processing the last string
        if (fast - slow < 3) {
            builder.append(input, slow, fast);
        } else {
            consumer.accept(builder);
        }

        //Recursive exit, ending with the same length
        if (input.length() == builder.length()) {
            return input;
        }

        return replaceConsecutiveChars(builder.toString());
    }

}
