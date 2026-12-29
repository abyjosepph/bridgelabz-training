package com.capgemini.training.javamethodslearning.level2;

/**
 * Finds the average, minimum and maximum of random 4-digit numbers.
 *
 * @since 28-12-2026
 */
public class RandomStatistics {
    public int[] generate4DigitRandomArray(int size) {
        int[] numbers = new int[size];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 9000) + 1000;
        }
        return numbers;
    }

    // Returns the average, minimum and maximum in that order
    public double[] findAverageMinMax(int[] numbers) {
        double sum = 0;
        int minimum = numbers[0];
        int maximum = numbers[0];
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
            minimum = Math.min(minimum, numbers[i]);
            maximum = Math.max(maximum, numbers[i]);
        }
        return new double[] {sum / numbers.length, minimum, maximum};
    }

    public static void main(String[] args) {
        RandomStatistics statistics = new RandomStatistics();
        int[] numbers = statistics.generate4DigitRandomArray(5);
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
        double[] result = statistics.findAverageMinMax(numbers);
        System.out.println("Average: " + result[0]);
        System.out.println("Minimum: " + (int) result[1]);
        System.out.println("Maximum: " + (int) result[2]);
    }
}
