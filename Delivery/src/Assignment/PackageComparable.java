package Assignment;

import java.util.ArrayList;
import java.util.Collections;

public class PackageComparable implements Comparable<PackageComparable> {
    String packageId;
    String deliveryZone;
    int priority;
    String deliveryAddress;
    double weight;

    // Constructor
    public PackageComparable(String packageId, String deliveryZone, int priority, String deliveryAddress, double weight) {
        this.packageId = packageId;
        this.deliveryZone = deliveryZone;
        this.priority = priority;
        this.deliveryAddress = deliveryAddress;
        this.weight = weight;
    }

    // Implement the compareTo method to compare by deliveryZone
    @Override
    public int compareTo(PackageComparable other) {
        // Sort by deliveryZone alphabetically
        return this.deliveryZone.compareTo(other.deliveryZone);
    }

    @Override
    public String toString() {
        return "Package{" +
                "ID='" + packageId + '\'' +
                ", Zone='" + deliveryZone + '\'' +
                ", Priority=" + priority +
                ", Address='" + deliveryAddress + '\'' +
                ", Weight=" + weight +
                '}';
    }

    public static void main(String[] args) {
        // Create package list
        PackageComparable pkg1 = new PackageComparable("P011", "North", 3, "19B St", 6.7);
        PackageComparable pkg2 = new PackageComparable("P022", "South", 1, "44A St", 2.3);
        PackageComparable pkg3 = new PackageComparable("P033", "East", 4, "27A St", 3.1);
        PackageComparable pkg4 = new PackageComparable("P044", "West", 2, "79B St", 0.8);

        // Create an ArrayList of packages
        ArrayList<PackageComparable> packages = new ArrayList<>();
        packages.add(pkg1);
        packages.add(pkg2);
        packages.add(pkg3);
        packages.add(pkg4);

        // Sort packages by deliveryZone using Comparable (alphabetically)
        Collections.sort(packages);

        // Output the sorted packages
        System.out.println("Sorted Packages by Delivery Zone (Alphabetically):");
        for (PackageComparable pkg : packages) {
            System.out.println(pkg);
        }
    }
}
