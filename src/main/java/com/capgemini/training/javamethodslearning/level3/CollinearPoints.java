package com.capgemini.training.javamethodslearning.level3;

import java.util.Scanner;

/**
 * Checks whether three points lie on one line.
 *
 * @since 28-12-2026
 */
public class CollinearPoints {
    // Cross multiplication avoids dividing by zero on vertical lines
    public static boolean isCollinearBySlope(int x1, int y1, int x2, int y2, int x3, int y3) {
        return (long) (y2 - y1) * (x3 - x2) == (long) (y3 - y2) * (x2 - x1)
                && (long) (y2 - y1) * (x3 - x1) == (long) (y3 - y1) * (x2 - x1);
    }

    public static boolean isCollinearByArea(int x1, int y1, int x2, int y2, int x3, int y3) {
        double area = 0.5 * (x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2));
        return area == 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter x1 y1 x2 y2 x3 y3: ");
        int x1 = input.nextInt();
        int y1 = input.nextInt();
        int x2 = input.nextInt();
        int y2 = input.nextInt();
        int x3 = input.nextInt();
        int y3 = input.nextInt();
        System.out.println("Collinear by slope: " + isCollinearBySlope(x1, y1, x2, y2, x3, y3));
        System.out.println("Collinear by area: " + isCollinearByArea(x1, y1, x2, y2, x3, y3));
        input.close();
    }
}
