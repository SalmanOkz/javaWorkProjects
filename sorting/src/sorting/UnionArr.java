package sorting;
import java.util.*;

public class UnionArr {
	
	public static int[] findUnion(int[] a, int[] b) {
		
		int[] combinedArrays = new int[a.length + b.length];
		System.arraycopy(a, 0, combinedArrays, 0, a.length);
		System.arraycopy(b, 0, combinedArrays, a.length, b.length);
		Set<Integer> uniqueElements = new HashSet<>();
		for(int element : combinedArrays) {
			uniqueElements.add(element);
		}
		int[] unionArray =new int[uniqueElements.size()];
		int i =0;
		for(int element : uniqueElements) {
			unionArray[i++] = element;
		}
		return unionArray;
		
	}
	

	public static void main(String[] args) {
		int[] a= {4,2,3};
		int[] b= {1,5,6};
		int[] unionArray = findUnion(a,b);
		System.out.println("Union of Array: "+ Arrays.toString(unionArray));

	}

}
