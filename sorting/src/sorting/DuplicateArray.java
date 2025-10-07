package sorting;

public class DuplicateArray {
	public static int findLargestArray(int[] arr) {
		if(arr==null || arr.length == 0) {
			System.out.println("Element is Null: ");
			return Integer.MIN_VALUE;
		}
		int largestElement = arr[0];
		for(int i=1; i<arr.length;i++) {
			if(arr[i] > largestElement) {
				largestElement = arr[i];
			}
		}
		return largestElement;
	}
	
	

	public static void main(String[] args) {
		int[] arr = {2,4,88,3};
		for(int i =0; i<arr.length;i++) {
			
				System.out.print("["+(i+1)+"]");
			}
		int largestElement = findLargestArray(arr);
		System.out.println("The largest elements in array: "+largestElement);
		
		}

	}


