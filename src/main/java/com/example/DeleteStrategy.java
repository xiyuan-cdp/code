package com.example;

import com.example.entity.ConsecutivePosition;

/**
 * directly delete chars
 */
public class DeleteStrategy extends ReplacementStrategy {
    @Override
    public String replaceChars(String input) {
        StringBuilder sb = new StringBuilder(input);
        // 反向遍历避免索引变化问题
        for (int i = consecutiveChars.size() - 1; i >= 0; i--) {
            ConsecutivePosition pos = consecutiveChars.get(i);
            if (pos.getStart() >= 0 && pos.getEnd() < sb.length()) {
                sb.delete(pos.getStart(), pos.getEnd() + 1);
            }
        }
        return sb.toString();
    }

}
