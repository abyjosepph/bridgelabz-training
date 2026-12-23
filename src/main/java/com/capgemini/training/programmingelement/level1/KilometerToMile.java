package com.capgemini.training.programmingelement.level1;

public class KilometerToMile {
    public static void main(String[] args) {
        double kilometers = 10.8;
        double kilometersPerMile = 1.6;
        double miles = kilometers / kilometersPerMile;

        System.out.printf("The distance %.1f km in miles is %.2f%n", kilometers, miles);
    }
}
