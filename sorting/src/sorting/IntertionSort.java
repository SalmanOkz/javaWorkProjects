package sorting;
import java.util.*;

public class IntertionSort {
	
    public static int[] InsSort(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for(int j = i; j > 0 && arr[j] < arr[j-1]; j--) {
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
            }
        }
        return arr;
    }
	
    public static void main(String[] args) {
        @SuppressWarnings("resource")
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
        int[] sortedArr = InsSort(arr);

        // Print the sorted array
        System.out.println("Sorted Array:");
        for (int i = 0; i < size; i++) {
            System.out.print(sortedArr[i] + " ");
        }
    }
}
