package com.mycompany.dpvsgreedy;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JustifierTest {

    private final JustificationStrategy greedy = new GreedyJustifier();
    private final JustificationStrategy dp = new DPJustifier();
    private final List<String> words = List.of(
            "This", "is", "a", "test", "of", "text", "justification"
    );
    private final int width = 10;

    @Test
    void producesNonEmptyOutputForBoth() {
        assertFalse(greedy.justify(words, width).isEmpty());
        assertFalse(dp.justify(words, width).isEmpty());
    }

    @Test
    void allLinesStayWithinWidth() {
        List<String> result = greedy.justify(words, width);
        for (String line : result) {
            assertTrue(line.length() <= width, "line too long: " + line);
        }
    }

    @Test
    void dpCostNeverExceedsGreedy() {
        List<String> greedyResult = greedy.justify(words, width);
        List<String> dpResult = dp.justify(words, width);
        int greedyCost = JustificationCost.computeCost(greedyResult, width);
        int dpCost = JustificationCost.computeCost(dpResult, width);
        assertTrue(dpCost <= greedyCost,
                () -> "DP cost " + dpCost + " should be <= greedy cost " + greedyCost);
    }

    @Test
    void greedyFailsOnCraftedCase() {
        List<String> tricky = List.of("AAA", "BB", "CC", "DDDDD");
        int narrowWidth = 6;
        List<String> greedyResult = greedy.justify(tricky, narrowWidth);
        List<String> dpResult = dp.justify(tricky, narrowWidth);
        int greedyCost = JustificationCost.computeCost(greedyResult, narrowWidth);
        int dpCost = JustificationCost.computeCost(dpResult, narrowWidth);
        assertTrue(dpCost < greedyCost,
                () -> "Expected DP cost lower than greedy (" + dpCost + " < " + greedyCost + ")");
    }
}
