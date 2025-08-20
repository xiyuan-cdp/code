package com.example;

import com.example.entity.ConsecutivePosition;
import org.w3c.dom.Node;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * replace chars Strategy
 */
public abstract class ReplacementStrategy {
    protected List<ConsecutivePosition> consecutiveChars;

    /**
     * remove chars function
     *
     * @param input input chars
     * @return returns a string without three consecutive repeating letters
     */
    abstract String replaceChars(String input);

    /**
     * base algorithm Additional operations can be operated directly consumer
     *
     * @param input    chars
     * @param consumer Additional operations
     * @return returns a string without three consecutive repeating letters
     */
    public String removeConsecutiveChars(String input) {

        Objects.requireNonNull(input);
        //Program exit, length less than three, ends directly
        if (input.length() < 3) {
            return input;
        }
        //Find consecutive characters
        consecutiveChars = findConsecutiveChars(input);
        //Replace consecutive characters
        String s = replaceChars(input);
        //Recursive exit, ending with the same length
        if (input.length() == s.length()) {
            return input;
        }

        return removeConsecutiveChars(s);
    }

    /**
     * Find the locations of three consecutive identical characters
     *
     * @param input input character
     * @return Returns the position of three consecutive identical characters
     */
    public List<ConsecutivePosition> findConsecutiveChars(String input) {
        List<ConsecutivePosition> result = new ArrayList<>();
        int slow = 0;
        for (int i = 1; i < input.length(); i++) {
            char c = input.charAt(slow);
            if (c != input.charAt(i)) {
                if (i - slow >= 3) {
                    ConsecutivePosition consecutivePosition = new ConsecutivePosition(slow, i - 1);
                    result.add(consecutivePosition);
                }
                slow = i;
            }
        }
        if (input.length() - slow >= 3) {
            ConsecutivePosition consecutivePosition = new ConsecutivePosition(slow, input.length() - 1);
            result.add(consecutivePosition);
        }
        return result;
    }



}
