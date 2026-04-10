import java.util.Arrays;
public class ArraySort {
    public static void main(String[] args) {
        int[] arr = {3,6,5,9,8};
        System.out.println("array:");
        for(int i = 0; i<arr.length;i++){
            System.out.print(arr[i] + " ");
        } Arrays.sort(arr);
        System.out.println("After Sorting:");
        for(int i = 0; i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
    }    
   
        }
    
    
   

