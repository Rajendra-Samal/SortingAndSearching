package SearchingAndSorting.com;

import java.util.Arrays;

public class MergeSort {
    //Time Complexity = O(n log n)
    public static void main(String[] args) {
        int[] a = {4, 3, 2, 5, 7, 6, 8, 1};
        a = sort(a);
        System.out.println(Arrays.toString(a));
    }

    public static int[] sort(int[] a) {
        if (a.length <= 1)
            return a;

        int mid = a.length / 2;
        int[] left = sort(Arrays.copyOfRange(a, 0, mid));
        int[] right = sort(Arrays.copyOfRange(a, mid, a.length));

        return merge(left, right);
    }

    public static int[] merge(int[] a, int[] b) {
        int[] c = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] < b[j])
                c[k++] = a[i++];
            else
                c[k++] = b[j++];
        }

        while (i < a.length)
            c[k++] = a[i++];

        while (j < b.length)
            c[k++] = b[j++];

        return c;
    }
}
