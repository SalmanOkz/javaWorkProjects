package sorting;

public class MissingElement {
	
	public static int missingNumber(int arr[]) {
		int n = arr.length + 1;
		int expectedSum = (n*(n+1))/2;
		int actualSum = 0;
		for(int element : arr) {
			actualSum += element;
		}
		
		
		return expectedSum - actualSum;
        
    }

	public static void main(String[] args) {
		
		int[] arr = {1, 2, 4, 5, 6, 3, 7, 8, 9};
		int missingElement = missingNumber(arr);
		System.out.println("Missing Element is:  "+ missingElement);
		
		
	}

}
