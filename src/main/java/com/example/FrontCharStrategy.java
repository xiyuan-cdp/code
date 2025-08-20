package com.example;

import com.example.entity.ConsecutivePosition;

/**
 * use the front char replace the consecutive chars
 */
public class FrontCharStrategy extends ReplacementStrategy {
    @Override
    public String replaceChars(String input) {
        StringBuilder sb = new StringBuilder(input);
        // 反向遍历避免索引变化问题
        for (int i = consecutiveChars.size() - 1; i >= 0; i--) {
            ConsecutivePosition pos = consecutiveChars.get(i);
            if (pos.getStart() >= 0 && pos.getEnd() < sb.length()) {
                if (pos.getStart() - 1 >= 0) {
                    sb.replace(pos.getStart(), pos.getEnd() + 1, String.valueOf(sb.charAt(pos.getStart() - 1)));
                } else {
                    sb.replace(pos.getStart(), pos.getEnd() + 1, "");
                }
            }
        }
        return sb.toString();
    }
}

