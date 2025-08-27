package Assignment;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// Package class (assuming it's the same as in the PackageCopy class)
class PackageCopy {
    String packageId;
    String deliveryZone;
    int priority;
    List<String> deliveryAddress;
    double weight;

    public PackageCopy(String packageId, String deliveryZone, int priority, List<String> deliveryAddress, double weight) {
        this.packageId = packageId;
        this.deliveryZone = deliveryZone;
        this.priority = priority;
        this.deliveryAddress = deliveryAddress;
        this.weight = weight;
    }
    public String toString() {
        return "PackageCopy{" +
                "ID='" + packageId + '\'' +
                ", Zone='" + deliveryZone + '\'' +
                ", Priority=" + priority +
                ", Address=" + deliveryAddress +
                ", Weight=" + weight +
                '}';}
}
public class DeliveryQueue {
    public static void main(String[] args) {
        // Create a Queue using LinkedList
        Queue<PackageCopy> packageQueue = new LinkedList<>();

        packageQueue.add(new PackageCopy("P011", "North", 3, List.of("19B St"), 6.7));
        packageQueue.add(new PackageCopy("P022", "South", 1, List.of("44A St"), 2.3));
        packageQueue.add(new PackageCopy("P033", "East", 4, List.of("27A St"), 3.1));
        packageQueue.add(new PackageCopy("P044", "West", 2, List.of("79B St"), 0.8));
        
        System.out.println("Processing packages in FIFO order:");
        while (!packageQueue.isEmpty()) {
            PackageCopy pkg = packageQueue.poll(); // Retrieves and removes the head of the queue
            System.out.println(pkg);
        }
    }
}
