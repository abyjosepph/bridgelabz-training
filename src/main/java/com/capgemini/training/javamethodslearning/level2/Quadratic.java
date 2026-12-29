package com.capgemini.training.javamethodslearning.level2;

import java.util.Scanner;

/**
 * Finds the roots of a quadratic equation.
 *
 * @since 28-12-2026
 */
public class Quadratic {
    // The handout shows b^2 + 4ac, but the correct delta is b^2 - 4ac
    public static double[] findRoots(double a, double b, double c) {
        double delta = Math.pow(b, 2) - 4 * a * c;
        if (delta > 0) {
            double root1 = (-b + Math.sqrt(delta)) / (2 * a);
            double root2 = (-b - Math.sqrt(delta)) / (2 * a);
            return new double[] {root1, root2};
        } else if (delta == 0) {
            return new double[] {-b / (2 * a)};
        }
        return new double[0];
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a, b and c: ");
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();
        if (a == 0) {
            System.out.println("a cannot be zero");
        } else {
            double[] roots = findRoots(a, b, c);
            if (roots.length == 0) {
                System.out.println("No real roots");
            }
            for (int i = 0; i < roots.length; i++) {
                System.out.println("Root: " + roots[i]);
            }
        }
        input.close();
    }
}
