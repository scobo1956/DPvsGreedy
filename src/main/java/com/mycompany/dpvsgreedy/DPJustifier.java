package com.mycompany.dpvsgreedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DPJustifier implements JustificationStrategy {

    @Override
    public List<String> justify(List<String> words, int maxWidth) {
        List<String> lines = new ArrayList<>();
        if (words == null || words.isEmpty() || maxWidth <= 0) {
            return lines;
        }

        int n = words.size();
        int[] dp = new int[n + 1];
        int[] nextBreak = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            int lineLength = -1;
            for (int j = i; j < n; j++) {
                lineLength += words.get(j).length() + 1;
                if (lineLength > maxWidth) {
                    break;
                }
                int cost;
                if (j == n - 1) {
                    cost = 0;
                } else {
                    int extraSpaces = maxWidth - lineLength;
                    cost = extraSpaces * extraSpaces * extraSpaces;
                }
                if (dp[j + 1] != Integer.MAX_VALUE && dp[i] > cost + dp[j + 1]) {
                    dp[i] = cost + dp[j + 1];
                    nextBreak[i] = j + 1;
                }
            }
        }

        int index = 0;
        while (index < n) {
            int breakPoint = nextBreak[index];
            if (breakPoint == 0) {
                breakPoint = index + 1;
            }
            StringBuilder line = new StringBuilder(words.get(index));
            for (int k = index + 1; k < breakPoint; k++) {
                line.append(' ').append(words.get(k));
            }
            lines.add(line.toString());
            index = breakPoint;
        }
        return lines;
    }
}
