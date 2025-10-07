package sorting;

public class EqualArray {
	
	public static int[] sort(int[] a ) {
		
		for(int i = 0; i<a.length-1;i++) {
			for(int j=0;j<a.length-i-1;j++) {
				if(a[j] > a[j+1]) {
					int temp = a[j];
					a[j] = a[j+1];
					a[j+1]=temp;
					
				}
				
				
			}
			
		}	
		return a;
	}
	public static int[] sort2(int[] b ) {
		
		for(int i = 0; i<b.length-1;i++) {
			for(int j=0;j<b.length-i-1;j++) {
				if(b[j] > b[j+1]) {
					int temp = b[j];
					b[j] = b[j+1];
					b[j+1]=temp;
					
				}
				
				
			}
			
		}	
		return b;
	}
	
	
	public static void EqArr(int[] a,int[] b) {
		boolean arrayEqual = true;
		for(int i = 0; i<a.length;i++) {
			
				if(a[i] != b[i]) {
					arrayEqual = false;
					break;
					
					
				}else {
					if(arrayEqual) {
						System.out.println("Arrays are equal: ");
					}else {
						System.out.println("Arrays are not equal: ");
					}
				}
			
		  }
			
		}
	

	public static void main(String[] args) {
		int[] a = {2,7,4,6,0,5};
		int[] b = {5,4,2,7,0,6};
		
		System.out.println("Unsorted Array:  ");
		for(int i = 0; i<a.length;i++) {
			
				System.out.println("\t");
				System.out.print("["+ a[i] + "]"+"[" + b[i]+"]");
			
		}
		sort(a);
		sort(b);
		System.out.println("\nSorted Array");
		for(int i = 0; i<a.length;i++) {
			
				System.out.println("\t");
				System.out.print("["+ a[i] + "]"+"[" + b[i]+"]");
			
		}
		EqArr(a,b);
		
	}

}
