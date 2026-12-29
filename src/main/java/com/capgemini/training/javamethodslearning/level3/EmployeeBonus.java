package com.capgemini.training.javamethodslearning.level3;

/**
 * Calculates the bonus of 10 employees of company Zara.
 *
 * @since 28-12-2026
 */
public class EmployeeBonus {
    // Columns: 0 = salary (5 digits), 1 = years of service
    public static double[][] generateEmployeeData(int employees) {
        double[][] data = new double[employees][2];
        for (int i = 0; i < employees; i++) {
            data[i][0] = (int) (Math.random() * 90000) + 10000;
            // The company is 10 years old
            data[i][1] = (int) (Math.random() * 10) + 1;
        }
        return data;
    }

    // Columns: 0 = new salary, 1 = bonus
    public static double[][] calculateBonus(double[][] data) {
        double[][] result = new double[data.length][2];
        for (int i = 0; i < data.length; i++) {
            double rate = data[i][1] > 5 ? 0.05 : 0.02;
            result[i][1] = data[i][0] * rate;
            result[i][0] = data[i][0] + result[i][1];
        }
        return result;
    }

    public static void displayTotals(double[][] data, double[][] result) {
        double oldTotal = 0;
        double newTotal = 0;
        double bonusTotal = 0;
        System.out.println("No\tYears\tOld Salary\tBonus\t\tNew Salary");
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%d\t%.0f\t%.2f\t%.2f\t\t%.2f%n",
                    i + 1, data[i][1], data[i][0], result[i][1], result[i][0]);
            oldTotal += data[i][0];
            newTotal += result[i][0];
            bonusTotal += result[i][1];
        }
        System.out.printf("Total\t\t%.2f\t%.2f\t%.2f%n", oldTotal, bonusTotal, newTotal);
    }

    public static void main(String[] args) {
        double[][] data = generateEmployeeData(10);
        displayTotals(data, calculateBonus(data));
    }
}
