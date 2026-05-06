package SearchingAndSorting.com;

public class QuickSort {
    //Time complexity =O(n^2) // O(n log n)

    public static void sort(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }

        int left= low;   //points to the start of the current subarray
        int right = high;  //points to the end of the current subarray
        int pivot = arr[(low + high) / 2]; // middle element value ( (low + high)/2 )

        while (left <= right) { //All elements smaller than pivot go to the left.
                                //All elements greater than pivot go to the right.
            while (arr[left] < pivot) {
                left++;
            }
            while (arr[right] > pivot) {
                right--;
            }
            if (left <= right) {  //Swap the elements at left and right (they are on the wrong side).
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        // Recursively sort both halves
        if (low < right) {
            sort(arr, low, right);
        }
        if (left < high) {
            sort(arr, left, high);
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 6, 1, 9, 3, 5, 78};
        sort(arr, 0, arr.length - 1);

        // Print array using normal for loop
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

