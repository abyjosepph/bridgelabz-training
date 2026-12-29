package com.capgemini.training.javamethodslearning.level3;

import java.util.Scanner;

/**
 * Finds the distance between two points and the line through them.
 *
 * @since 28-12-2026
 */
public class DistanceAndLine {
    public static double findDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    // Returns the slope and the y-intercept
    public static double[] findLine(double x1, double y1, double x2, double y2) {
        double slope = (y2 - y1) / (x2 - x1);
        double intercept = y1 - slope * x1;
        return new double[] {slope, intercept};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter x1 y1 x2 y2: ");
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();
        System.out.printf("Distance: %.2f%n", findDistance(x1, y1, x2, y2));
        if (x1 == x2) {
            System.out.println("Vertical line: x = " + x1);
        } else {
            double[] line = findLine(x1, y1, x2, y2);
            System.out.printf("Line: y = %.2f * x + %.2f%n", line[0], line[1]);
        }
        input.close();
    }
}
