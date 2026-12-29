package com.capgemini.training.javamethodslearning.level3;

/**
 * Finds the shortest, tallest and mean height of a football team.
 *
 * @since 28-12-2026
 */
public class FootballTeamHeights {
    public static int findSum(int[] heights) {
        int sum = 0;
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }
        return sum;
    }

    public static double findMean(int[] heights) {
        return (double) findSum(heights) / heights.length;
    }

    public static int findShortest(int[] heights) {
        int shortest = heights[0];
        for (int i = 1; i < heights.length; i++) {
            shortest = Math.min(shortest, heights[i]);
        }
        return shortest;
    }

    public static int findTallest(int[] heights) {
        int tallest = heights[0];
        for (int i = 1; i < heights.length; i++) {
            tallest = Math.max(tallest, heights[i]);
        }
        return tallest;
    }

    public static void main(String[] args) {
        int[] heights = new int[11];
        for (int i = 0; i < heights.length; i++) {
            // Random height from 150 to 250 cm
            heights[i] = (int) (Math.random() * 101) + 150;
            System.out.print(heights[i] + " ");
        }
        System.out.println();
        System.out.println("Shortest: " + findShortest(heights));
        System.out.println("Tallest: " + findTallest(heights));
        System.out.printf("Mean: %.2f%n", findMean(heights));
    }
}
