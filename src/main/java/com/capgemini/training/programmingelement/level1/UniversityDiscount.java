package com.capgemini.training.programmingelement.level1;

/**
 * University discount practice program.
 *
 * @since 23-12-2026
 */
public class UniversityDiscount {
    public static void main(String[] args) {
        double fee = 125000;
        double discountPercent = 10;
        double discount = fee * discountPercent / 100;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + finalFee);
    }
}
