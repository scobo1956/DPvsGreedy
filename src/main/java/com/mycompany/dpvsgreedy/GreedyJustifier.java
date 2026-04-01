package com.mycompany.dpvsgreedy;

import java.util.ArrayList;
import java.util.List;

public class GreedyJustifier implements JustificationStrategy {

    @Override
    public List<String> justify(List<String> words, int maxWidth) {
        List<String> lines = new ArrayList<>();
        if (words == null || words.isEmpty() || maxWidth <= 0) {
            return lines;
        }

        int i = 0;
        while (i < words.size()) {
            int lineLength = words.get(i).length();
            int j = i + 1;
            while (j < words.size() && lineLength + 1 + words.get(j).length() <= maxWidth) {
                lineLength += 1 + words.get(j).length();
                j++;
            }
            StringBuilder line = new StringBuilder(words.get(i));
            for (int k = i + 1; k < j; k++) {
                line.append(' ').append(words.get(k));
            }
            lines.add(line.toString());
            i = j;
        }
        return lines;
    }
}
