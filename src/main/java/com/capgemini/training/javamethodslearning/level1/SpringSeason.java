package com.capgemini.training.javamethodslearning.level1;

/**
 * Checks for spring season using month and day from the command line.
 *
 * @since 28-12-2026
 */
public class SpringSeason {
    public static boolean isSpringSeason(int month, int day) {
        return (month == 3 && day >= 20 && day <= 31)
                || (month == 4 && day >= 1 && day <= 30)
                || (month == 5 && day >= 1 && day <= 31)
                || (month == 6 && day >= 1 && day <= 20);
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Give the month and day after the file name");
            return;
        }
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        System.out.println(isSpringSeason(month, day) ? "Its a Spring Season" : "Not a Spring Season");
    }
}
