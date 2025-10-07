package sorting;
import java.util.*;

public class BubbleSort {
	
	
	public static void BSort(int[] arr) {
		int n = arr.length;
		for(int i =0; i < n-1; i++) {
			for(int j=0; j<n-i-1;j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
	        }
		}
	}
}
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array you want to sort: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		for(int i =0; i < size; i++) {
			
				System.out.print("Element Position {" + i + "}");
				arr[i] = sc.nextInt();
				}
		// Get the identity hash code of the array
        int arrayHashCode = System.identityHashCode(arr[5]);
        System.out.println("Identity Hash Code of Array: " + arrayHashCode);
				
			
	    BSort(arr);
	
		System.out.println("\n Sorted Array:::: ");
		for (int i = 0; i < size; i++) {
			System.out.println(arr[i] + " ");
		}
			
	}
		

}


