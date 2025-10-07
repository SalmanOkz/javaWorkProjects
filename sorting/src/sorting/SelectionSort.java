package sorting;
import java.util.*;

public class SelectionSort {
	
    public static void SelSort(int[] arr) {
    	int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
        	int index = i;
            for(int j = i + 1; j < n; j++) {
               if(arr[j]<arr[index]) {
            	   index = j;
               }
            }
            int temp = arr[index];
            arr[index]=arr[i];
            arr[i]=temp;
        }
        
    }
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");

        int size = sc.nextInt();

        // User inputs the array values
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Element at position " + i + ": ");
            arr[i] = sc.nextInt();
        }

        // Sorting the array using Insertion Sort
        SelSort(arr);

        // Print the sorted array
        System.out.println("Sorted Array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
