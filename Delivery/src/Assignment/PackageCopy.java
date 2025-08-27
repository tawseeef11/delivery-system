package Assignment;

import java.util.List;

public class PackageCopy {
    String packageId;          // Immutable
    String deliveryZone;       // Immutable
    int priority;              // Primitive type
    List<String> deliveryAddress; // Mutable field
    double weight;             // Primitive type

    // Constructor accepting List<String> for deliveryAddress
    public PackageCopy(String packageId, String deliveryZone, int priority, List<String> deliveryAddress, double weight) {
        this.packageId = packageId;
        this.deliveryZone = deliveryZone;
        this.priority = priority;
        this.deliveryAddress = deliveryAddress;
        this.weight = weight;
    }

    // Constructor accepting String for deliveryAddress
    public PackageCopy(String packageId, String deliveryZone, int priority, String deliveryAddress, double weight) {
        this(packageId, deliveryZone, priority, List.of(deliveryAddress), weight); // Converts String to List<String>
    }

    // Shallow Copy
    public PackageCopy shallowCopy() {
        return new PackageCopy(this.packageId, this.deliveryZone, this.priority, this.deliveryAddress, this.weight);
    }

    // Deep Copy
    public PackageCopy deepCopy() {
        return new PackageCopy(this.packageId, this.deliveryZone, this.priority, new java.util.ArrayList<>(this.deliveryAddress), this.weight);
    }

    @Override
    public String toString() {
        return "PackageCopy{" +
                "ID='" + packageId + '\'' +
                ", Zone='" + deliveryZone + '\'' +
                ", Priority=" + priority +
                ", Address=" + deliveryAddress +
                ", Weight=" + weight +
                '}';
    }

    public static void main(String[] args) {
        // Original package
        List<String> address = new java.util.ArrayList<>();
        address.add("19B St");
        PackageCopy originalPackage = new PackageCopy("P011", "North", 3, address, 6.7);

        // Shallow copy
        PackageCopy shallowCopiedPackage = originalPackage.shallowCopy();
        shallowCopiedPackage.deliveryAddress.clear(); // Clear the address list
        shallowCopiedPackage.deliveryAddress.add("124S St"); // Replace with new address
        shallowCopiedPackage.priority = 5; // Modify priority in shallow copy
        System.out.println("Shallow Copy Test:");
        System.out.println("Original Package: " + originalPackage);
        System.out.println("Shallow Copied Package: " + shallowCopiedPackage);

        // Deep Copy
        PackageCopy deepCopiedPackage = originalPackage.deepCopy();
        deepCopiedPackage.deliveryAddress.clear(); // Clear the address list
        deepCopiedPackage.deliveryAddress.add("789Z St"); // Replace with new address
        deepCopiedPackage.priority = 7; // Modify priority in deep copy
        System.out.println("\nDeep Copy Test:");
        System.out.println("Original Package: " + originalPackage);
        System.out.println("Deep Copied Package: " + deepCopiedPackage);
    }
}
