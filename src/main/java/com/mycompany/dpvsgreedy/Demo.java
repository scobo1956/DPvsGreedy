package com.mycompany.dpvsgreedy;

import java.util.List;

public class Demo {

    public static void main(String[] args) {
        List<String> words = List.of(
                "This", "is", "a", "test", "of", "text", "justification",
                "to", "show", "how", "greedy", "walks", "away", "from", "optimal"
        );
        int width = 16;

        JustificationStrategy greedyStrategy = new GreedyJustifier();
        JustificationStrategy dpStrategy = new DPJustifier();

        printResult("Greedy", words, width, greedyStrategy);
        printResult("Dynamic Programming", words, width, dpStrategy);
    }

    private static void printResult(String label, List<String> words, int width, JustificationStrategy strategy) {
        List<String> lines = strategy.justify(words, width);
        int cost = JustificationCost.computeCost(lines, width);
        System.out.println(label + " (cost=" + cost + ", lines=" + lines.size() + "):");
        for (String line : lines) {
            System.out.println("  " + line);
        }
        System.out.println();
    }
}
