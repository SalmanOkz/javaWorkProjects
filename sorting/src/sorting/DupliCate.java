package sorting;
import java.util.ArrayList;
import java.util.List;
public class DupliCate {
	
	public static List<Integer> findDuplicate(int[] arr){
		List<Integer> result = new ArrayList<>();
		for(int i = 0; i < arr.length; i++) {
			int index = Math.abs(arr[i]);
			if(arr[index]>=0) {
				arr[index]= -arr[index];
			}else {
				result.add(index);
			}
			
		}
		if(result.isEmpty()) {
			result.add(-1);
		}else {
			result.sort(null);
		}
		return result;
		
	}

	public static void main(String[] args) {
		
		 int[] arr = {1, 2, 3, 4, 2, 5, 6, 7, 3, 8, 9, 1, 10, 11};

	        System.out.println("Original Array: " + java.util.Arrays.toString(arr));

	        // Find and print duplicate elements
	        List<Integer> duplicates = findDuplicate(arr);
	        System.out.println("Duplicate : " + duplicates);
	}
		
		
		
	}
                     

