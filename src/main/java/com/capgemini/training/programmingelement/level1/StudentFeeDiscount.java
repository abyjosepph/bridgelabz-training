package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Student fee discount practice program.
 *
 * @since 23-12-2026
 */
public class StudentFeeDiscount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student fee: ");
        double fee = input.nextDouble();
        System.out.print("Enter discount percent: ");
        double discountPercent = input.nextDouble();

        double discount = fee * discountPercent / 100;
        double finalFee = fee - discount;

        System.out.println("The discount amount is INR " + discount
                + " and final discounted fee is INR " + finalFee);

        input.close();
    }
}
