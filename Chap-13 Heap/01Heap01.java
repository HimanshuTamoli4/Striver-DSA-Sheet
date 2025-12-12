import java.util.*;

// ------------------ MAX HEAP ------------------

class MaxHeap {
    int[] arr;
    int capacity;
    int size;

    MaxHeap(int capacity) {
        this.arr = new int[capacity + 1]; // 1-based indexing
        this.capacity = capacity;
        this.size = 0;
    }

    void insert(int val) {
        if (size == capacity) {
            System.out.println("Heap Overflow");
            return;
        }

        size++;
        int index = size;
        arr[index] = val;

        while (index > 1) {
            int parent = index / 2;
            if (arr[index] > arr[parent]) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    int deleteRoot() {
        if (size == 0) return -1;

        int root = arr[1];
        arr[1] = arr[size];
        size--;

        int index = 1;
        while (true) {
            int left = 2 * index;
            int right = 2 * index + 1;
            int largest = index;

            if (left <= size && arr[left] > arr[largest]) largest = left;
            if (right <= size && arr[right] > arr[largest]) largest = right;

            if (largest == index) break;

            swap(index, largest);
            index = largest;
        }

        return root;
    }

    void printHeap() {
        for (int i = 1; i <= size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    private void swap(int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}

// ------------------ MIN HEAP ------------------

class MinHeap {
    int[] arr;
    int capacity;
    int size;

    MinHeap(int capacity) {
        this.arr = new int[capacity + 1];
        this.capacity = capacity;
        this.size = 0;
    }

    void insert(int val) {
        if (size == capacity) {
            System.out.println("Heap Overflow");
            return;
        }

        size++;
        int index = size;
        arr[index] = val;

        // Move up for min-heap (swap with parent if smaller)
        while (index > 1) {
            int parent = index / 2;
            if (arr[index] < arr[parent]) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    int deleteRoot() {
        if (size == 0) return -1;

        int root = arr[1];
        arr[1] = arr[size];
        size--;

        int index = 1;

        while (true) {
            int left = 2 * index;
            int right = 2 * index + 1;
            int smallest = index;

            if (left <= size && arr[left] < arr[smallest]) smallest = left;
            if (right <= size && arr[right] < arr[smallest]) smallest = right;

            if (smallest == index) break;

            swap(index, smallest);
            index = smallest;
        }

        return root;
    }

    void printHeap() {
        for (int i = 1; i <= size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    private void swap(int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}

// ------------------ HEAPIFY FUNCTIONS ------------------

class HeapUtils {

    // MAX HEAPIFY
    static void heapifyMax(int[] arr, int n, int index) {
        int left = 2 * index;
        int right = left + 1;

        int largest = index;

        if (left <= n && arr[left] > arr[largest]) largest = left;
        if (right <= n && arr[right] > arr[largest]) largest = right;

        if (largest != index) {
            swap(arr, index, largest);
            heapifyMax(arr, n, largest);
        }
    }

    // MIN HEAPIFY
    static void heapifyMin(int[] arr, int n, int index) {
        int left = 2 * index;
        int right = left + 1;

        int smallest = index;

        if (left <= n && arr[left] < arr[smallest]) smallest = left;
        if (right <= n && arr[right] < arr[smallest]) smallest = right;

        if (smallest != index) {
            swap(arr, index, smallest);
            heapifyMin(arr, n, smallest);
        }
    }

    // BUILD MAX HEAP
    static void buildMaxHeap(int[] arr, int n) {
        for (int i = n / 2; i > 0; i--) {
            heapifyMax(arr, n, i);
        }
    }

    // BUILD MIN HEAP
    static void buildMinHeap(int[] arr, int n) {
        for (int i = n / 2; i > 0; i--) {
            heapifyMin(arr, n, i);
        }
    }

    // HEAP SORT WITH MAX HEAP
    static void heapSortMax(int[] arr, int n) {
        while (n > 1) {
            swap(arr, 1, n);
            n--;
            heapifyMax(arr, n, 1);
        }
    }

    // HEAP SORT WITH MIN HEAP
    static void heapSortMin(int[] arr, int n) {
        while (n > 1) {
            swap(arr, 1, n);
            n--;
            heapifyMin(arr, n, 1);
        }
    }

    private static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}

// ------------------ MAIN ------------------

public class Main {
    public static void main(String[] args) {

        int[] arr = {-1, 5, 10, 15, 20, 25, 12}; // 1-based indexing
        int n = 6;

        // -------- MAX HEAP --------
        System.out.println("Building Max Heap:");
        HeapUtils.buildMaxHeap(arr, n);
        for (int i = 1; i <= n; i++) System.out.print(arr[i] + " ");
        System.out.println();

        // Heap Sort (Max Heap)
        HeapUtils.heapSortMax(arr, n);
        System.out.println("Heap Sort using Max Heap:");
        for (int i = 1; i <= n; i++) System.out.print(arr[i] + " ");
        System.out.println();


        // -------- MIN HEAP --------
        MinHeap minH = new MinHeap(20);
        minH.insert(5);
        minH.insert(10);
        minH.insert(3);
        minH.insert(7);

        System.out.println("\nMinHeap after insertions:");
        minH.printHeap();

        System.out.println("Deleted root from MinHeap: " + minH.deleteRoot());
        System.out.println("MinHeap after deletion:");
        minH.printHeap();
    }
}
