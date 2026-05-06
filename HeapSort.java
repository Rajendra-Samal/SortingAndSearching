package SearchingAndSorting.com;

public class HeapSort {
    // Heapify subtree rooted at index i, heap size n
    void heapify(int[] arr, int n, int i) {
        int largest = i;      // Root
        int left = 2 * i + 1; // Left child
        int right = 2 * i + 2;// Right child

        // Check if left child > root
        if (left < n && arr[left] > arr[largest])
            largest = left;

        // Check if right child > largest
        if (right < n && arr[right] > arr[largest])
            largest = right;

        // Swap and continue heapify if largest != root
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            heapify(arr, n, largest);
        }
    }

    void sort(int[] arr) {
        int n = arr.length;

        // Build max-heap (O(n))
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        // Extract max n times (O(n log n))
        for (int i = n - 1; i > 0; i--) {
            // Swap root with last
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // Heapify reduced heap
            heapify(arr, i, 0);
        }
    }

    // Test: Input {12,11,13,5,6,7} → Output {5,6,7,11,12,13}
    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7};
        new HeapSort().sort(arr);
        for (int num : arr)
            System.out.print(num + " ");
    }
}
