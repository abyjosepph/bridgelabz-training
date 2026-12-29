package com.capgemini.training.controlflow.level3;

/**
 * Day of week practice program.
 *
 * @since 25-12-2026
 */
public class DayOfWeek {
    public static void main(String[] args) {
        // Check that month, day and year are given as command line arguments
        if (args.length < 3) {
            System.out.println("Usage: java DayOfWeek <month> <day> <year>");
            return;
        }

        // Read month, day and year
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        // Apply the Gregorian calendar formulas
        int adjustedYear = year - (14 - month) / 12;
        int yearValue = adjustedYear + adjustedYear / 4 - adjustedYear / 100 + adjustedYear / 400;
        int adjustedMonth = month + 12 * ((14 - month) / 12) - 2;
        int dayOfWeek = (day + yearValue + 31 * adjustedMonth / 12) % 7;

        // Display the day (0 = Sunday, 1 = Monday, ...)
        System.out.println(dayOfWeek);
    }
}
