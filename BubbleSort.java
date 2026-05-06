package SearchingAndSorting.com;
//compares adjacent elements, and swaps them if they are in the wrong order.
public class BubbleSort {
   //Time complexity =O(n^2)
    public static void printArray(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
    }
    public static void main(String[] args) {
          //bubble sort
        int[] arr = {33,21,56,43,44,12,11};
        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-1-i; j++){
                if(arr[j]>arr[j+1]){
                    //swap
                    int temp=arr[j]; //store the value of j into temp
                    arr[j]=arr[j+1]; //j+1 value store in j
                    arr[j+1]=temp;   //
                }
            }
        }
        printArray(arr);

    }
}
