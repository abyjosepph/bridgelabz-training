package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Travel computation practice program.
 *
 * @since 28-12-2026
 */
public class TravelComputation {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Names of the traveller and the cities
        System.out.print("Enter name: ");
        String name = input.nextLine();
        System.out.print("Enter from city: ");
        String fromCity = input.nextLine();
        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();
        System.out.print("Enter to city: ");
        String toCity = input.nextLine();

        // Distances in miles and times in minutes
        System.out.print("Enter miles from start to via city: ");
        double distanceFromToVia = input.nextDouble();
        System.out.print("Enter miles from via city to end: ");
        double distanceViaToFinalCity = input.nextDouble();
        System.out.print("Enter minutes from start to via city: ");
        int timeFromToVia = input.nextInt();
        System.out.print("Enter minutes from via city to end: ");
        int timeViaToFinalCity = input.nextInt();

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + " from " + fromCity
                + " to " + toCity + " via " + viaCity + " is " + totalDistance
                + " miles and the Total Time taken is " + totalTime + " minutes");

        // Close the Scanner
        input.close();
    }
}
