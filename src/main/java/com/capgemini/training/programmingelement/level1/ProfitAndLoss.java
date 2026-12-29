package com.capgemini.training.programmingelement.level1;

/**
 * Profit and loss practice program.
 *
 * @since 23-12-2026
 */
public class ProfitAndLoss {
    public static void main(String[] args) {
        int costPrice = 129;
        int sellingPrice = 191;
        int profit = sellingPrice - costPrice;
        double profitPercentage = (double) profit / costPrice * 100;

        System.out.printf("The Cost Price is INR %d and Selling Price is INR %d%n"
                + "The Profit is INR %d and the Profit Percentage is %.2f%n",
                costPrice, sellingPrice, profit, profitPercentage);
    }
}
