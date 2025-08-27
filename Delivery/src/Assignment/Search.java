package Assignment;

import java.util.ArrayList;

public class Search {
    public static Assignment.Package binarySearch(ArrayList<Assignment.Package> packages, String targetId) {
        int low = 0, high = packages.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            Assignment.Package midPackage = packages.get(mid);

            if (midPackage.packageId.equals(targetId)) { // Ensure packageId is accessible
                return midPackage;
            } else if (midPackage.packageId.compareTo(targetId) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null; // Not found
    }

    public static void main(String[] args) {
        ArrayList<Assignment.Package> packages = new ArrayList<>();
        packages.add(new Assignment.Package("P011", "North", 3, "19B St", 6.7));
        packages.add(new Assignment.Package("P022", "South", 1, "44A St", 2.3));;
        packages.add(new Assignment.Package("P033", "East", 4, "27A St", 3.1));
        packages.add(new Assignment.Package("P044", "West", 2, "79B st", 0.8));

        // Step 1: Sort the packages by priority before performing binary search
        Sorting.bubbleSort(packages);  // Call the bubbleSort method from the Sorting class

        String searchId = "P022";
        Assignment.Package found = binarySearch(packages, searchId);

        if (found != null) {
            System.out.println("Package found: " + found);
        } else {
            System.out.println("Package with ID " + searchId + " not found.");
        }
    }

    public static class Package {
        String packageId;
        String deliveryZone;
        int priority;
        String deliveryAddress;
        double weight;

        public Package(String packageId, String deliveryZone, int priority, String deliveryAddress, double weight) {
            this.packageId = packageId;
            this.deliveryZone = deliveryZone;
            this.priority = priority;
            this.deliveryAddress = deliveryAddress;
            this.weight = weight;
        }

        
        public String toString() {
            return "Package{" +
                    "ID='" + packageId + '\'' +
                    ", Priority=" + priority +
                    ", Zone='" + deliveryZone + '\'' +
                    '}';
        }
    }
}
