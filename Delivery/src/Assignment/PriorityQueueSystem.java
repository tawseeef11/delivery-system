package Assignment;

import java.util.LinkedList;
import java.util.List;

public class PriorityQueueSystem {
private LinkedList<PackageCopy> list;

    public PriorityQueueSystem() {
        list = new LinkedList<>();
    }
    public void insert(PackageCopy pkg) {
        int i = 0;
        while (i < list.size() && list.get(i).priority <= pkg.priority) {
            i++;
        }
        list.add(i, pkg);
    }
    public void processQueue() {
        // Print packages in order of their priority
        for (PackageCopy pkg : list) {
            System.out.println(pkg);
        }
    }
    public static void main(String[] args) {
        PriorityQueueSystem priorityQueue = new PriorityQueueSystem();

        // Add packages to the Priority Queue
        priorityQueue.insert(new PackageCopy("P011", "North", 3, List.of("19B St"), 6.7));
        priorityQueue.insert(new PackageCopy("P022", "South", 1, List.of("44A St"), 2.3));
        priorityQueue.insert(new PackageCopy("P033", "East", 4, List.of("27A St"), 3.1));
        priorityQueue.insert(new PackageCopy("P044", "West", 2, List.of("79B St"), 0.8));

        // Process and print packages in priority order
        System.out.println("Processing packages in priority order:");
        priorityQueue.processQueue();
    }
}
