package com.capgemini.training.programmingelement.level1;

/**
 * Earth volume practice program.
 *
 * @since 23-12-2026
 */
public class EarthVolume {
    public static void main(String[] args) {
        double radiusInKm = 6378;
        double kilometersPerMile = 1.6;
        double radiusInMiles = radiusInKm / kilometersPerMile;
        double volumeInKm = (4.0 / 3.0) * Math.PI * Math.pow(radiusInKm, 3);
        double volumeInMiles = (4.0 / 3.0) * Math.PI * Math.pow(radiusInMiles, 3);

        System.out.printf("The volume of earth in cubic kilometers is %.2f "
                + "and cubic miles is %.2f%n",
                volumeInKm, volumeInMiles);
    }
}
