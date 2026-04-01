package com.mycompany.dpvsgreedy;

import java.util.List;

public final class JustificationCost {

    private JustificationCost() {
        // utility class
    }

    public static int computeCost(List<String> lines, int maxWidth) {
        if (lines == null || lines.isEmpty()) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < lines.size() - 1; i++) {
            int extraSpaces = maxWidth - lines.get(i).length();
            total += extraSpaces * extraSpaces * extraSpaces;
        }
        return total;
    }
}
