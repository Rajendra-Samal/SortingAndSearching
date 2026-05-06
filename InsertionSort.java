package SearchingAndSorting.com;

public class InsertionSort {
     //Time complexity=O(n^2)
    public static void printArray(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
    //Insertion sort
    public static void main(String[] args) {
       int[] arr = {4,3,5,3,8,6,7,9};
       for(int i=1; i<arr.length; i++){ //Why start at 1? Because we assume the first element is "already sorted"
            int key=arr[i]; //
            int j=i-1;  //j is initialized to point to the element just before key.
           while (j >= 0 && arr[j] > key) { //

               arr[j+1]=arr[j];
               j--;
           }
           arr[j+1]=key;

       }
       printArray(arr);

    }
}
