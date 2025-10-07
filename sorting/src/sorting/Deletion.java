package sorting;

import java.util.*;

public class Deletion {
    
    public static int[] deleteElement(int[] arr, int position) {
        if (position < 0 || position >= arr.length) {
            System.out.println("Invalid position for deletion.");
            return arr;
        }

        // Shift elements to fill the gap
        for (int i = position; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }

        // Create a new array with one less element
        int[] newArray = new int[arr.length - 1];
        System.arraycopy(arr, 0, newArray, 0, newArray.length);

        System.out.println("Element at position " + position + " deleted.");
        return newArray;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input array size
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        // Input array elements
        int[] arr = new int[size];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element at position " + i + ": ");
            arr[i] = scanner.nextInt();
        }

        // Input position for deletion
        System.out.print("Enter the position for deletion: ");
        int position = scanner.nextInt();

        // Perform deletion
        int[] newArray = deleteElement(arr, position);

        // Print the modified array
        System.out.println("Array after deletion:");
        for (int i : newArray) {
            System.out.print(i + " ");
        }
    }
}
