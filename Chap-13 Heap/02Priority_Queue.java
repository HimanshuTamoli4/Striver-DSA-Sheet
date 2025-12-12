import java.util.*;

public class Main {
    public static void main(String[] args) {

        // ------------------ MIN HEAP ------------------
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // Min-heap by default

        minHeap.add(3);
        minHeap.add(6);
        minHeap.add(9);
        minHeap.add(4);
        minHeap.add(8);

        System.out.println("Min-Heap:");
        System.out.println("Top element: " + minHeap.peek());
        minHeap.poll();

        System.out.println("Size: " + minHeap.size());
        System.out.println("Top element: " + minHeap.peek());
        minHeap.poll();

        System.out.println("Top element: " + minHeap.peek());
        minHeap.poll();

        System.out.println("Top element: " + minHeap.peek());
        minHeap.poll();

        System.out.println("Top element: " + minHeap.peek());
        minHeap.poll();

        if (minHeap.isEmpty()) {
            System.out.println("Min heap is empty");
        } else {
            System.out.println("Min heap is not empty");
        }


        // ------------------ MAX HEAP ------------------
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        maxHeap.add(3);
        maxHeap.add(6);
        maxHeap.add(9);
        maxHeap.add(4);
        maxHeap.add(8);

        System.out.println("\nMax-Heap:");
        System.out.println("Top element: " + maxHeap.peek());
        maxHeap.poll();

        System.out.println("Top element: " + maxHeap.peek());
        maxHeap.poll();

        System.out.println("Top element: " + maxHeap.peek());
        maxHeap.poll();

        System.out.println("Top element: " + maxHeap.peek());
        maxHeap.poll();

        System.out.println("Top element: " + maxHeap.peek());
        maxHeap.poll();

        System.out.println("Size: " + maxHeap.size());

        if (maxHeap.isEmpty()) {
            System.out.println("Max heap is empty");
        } else {
            System.out.println("Max heap is not empty");
        }

    }
}
