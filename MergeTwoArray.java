package SearchingAndSorting.com;
//import java.util.Arrays;
public class MergeTwoArray {
    public static void main(String[] args) {
        int[] arr1 = {2, 3, 5, 7};   // sorted
        int[] arr2 = {4, 4, 5, 8};   // sorted
        int[] arr3 = new int[arr1.length + arr2.length];

        int left = 0, right = 0, index = 0;

        // merge process
        while (left < arr1.length && right < arr2.length) {
            if (arr1[left] < arr2[right]) {
                arr3[index++] = arr1[left++];
            } else {
                arr3[index++] = arr2[right++];
            }
        }

        // remaining elements from arr1
        while (left < arr1.length) {
            arr3[index++] = arr1[left++];
        }

        // remaining elements from arr2
        while (right < arr2.length) {
            arr3[index++] = arr2[right++];
        }

        // print merged array without Arrays.toString
        System.out.print("Merged Array: ");
        for (int i = 0; i < arr3.length; i++) {
            System.out.print(arr3[i] + " ");
        }
    }
}
