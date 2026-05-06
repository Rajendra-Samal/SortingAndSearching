package SearchingAndSorting.com;
// selects the smallest element from the unsorted portion and places it at the
// beginning of the sorted portion.
public class SelectionSort {
  //Time complexity = O(n^2)
    public static void printArray(int[] arr) {
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 7, 5, 9, 4, 3, 6};
        for (int i=0; i<arr.length; i++){
            int smallElement = i;
            for(int j=i+1; j<arr.length; j++){
                if(arr[smallElement]>arr[j]){
                    smallElement=j;
                }
            }
            int temp=arr[smallElement];
            arr[smallElement]=arr[i];
            arr[i]=temp;
        }
        printArray(arr);

    }
}
