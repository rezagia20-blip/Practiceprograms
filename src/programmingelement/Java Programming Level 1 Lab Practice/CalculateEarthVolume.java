public class CalculateEarthVolume {
    public static void main(String[] args) {
        double r = 6378;
        double pi = 3.14;
        double cubicKilometers = (4.0 / 3.0) * pi * r * r * r;
        double cubicMiles = cubicKilometers /(1.609344 * 1.609344 * 1.609344);
        System.out.println("Volume in cubic kilometers: " + cubicKilometers);
        System.out.println("Volume in cubic miles: " + cubicMiles);
    }
}