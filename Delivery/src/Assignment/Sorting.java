package Assignment;
import java.util.ArrayList;

class Package {
    public String packageId;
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

    @Override
    public String toString() {
        return "Package{" +
                "ID='" + packageId + '\'' +
                ", Priority=" + priority +
                ", Zone='" + deliveryZone + '\'' +
                '}';
    }
}

public class Sorting {

    // Bubble Sort
    public static void bubbleSort(ArrayList<Package> packages) {
        int n = packages.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (packages.get(j).priority > packages.get(j + 1).priority) {
                    // Swap packages[j] and packages[j+1]
                    Package temp = packages.get(j);
                    packages.set(j, packages.get(j + 1));
                    packages.set(j + 1, temp);
                }
            }
        }
    }

    public static void main(String[] args) {
        ArrayList<Package> packages = new ArrayList<>();
        packages.add(new Package("P011", "North", 3, "19B St", 6.7));
        packages.add(new Package("P022", "South", 1, "44A St", 2.3));
        packages.add(new Package("P033", "East", 4, "27A St", 3.1));
        packages.add(new Package("P044", "West", 2, "79B st", 0.8));

        System.out.println("Before BubbleSorting:");
        for (Package p : packages) {
            System.out.println(p);
        }

        bubbleSort(packages);

        System.out.println("\nAfter BubbleSorting:");
        for (Package p : packages) {
            System.out.println(p);
        }
    }
}
