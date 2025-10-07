package sorting;
import java.util.*;

public class BubbleSort2D {

	public static void BS2D(int[][] Arr) {
		int n = Arr.length*Arr[0].length;
		for(int k = 0; k < n-1; k++) {
			for(int i = 0; i < n-k-1; i++) {
				int rows1 = i / Arr[0].length;
				int cols1 = i % Arr[0].length;
				int rows2 = (i+1) / Arr[0].length;
				int cols2 = (i+1) % Arr[0].length;
				if(Arr[rows1][cols1]>Arr[rows2][cols2]) {
					
					int temp = Arr[rows1][cols1];
					Arr[rows1][cols1]=Arr[rows2][cols2];
					Arr[rows2][cols2] = temp;
					
				}
			}
		}
		
		
	}
	
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the value of array AS rows & cols:   ");
	
	int rows =sc.nextInt();
	
	int cols =sc.nextInt();
	int[][] Arr = new int[rows][cols];
	
	
	System.out.println("Enter Element for 2D Array :::");
	for(int i=0;i<rows;i++) {
		for(int j = 0; j < cols; j++) {
			System.out.println("Element at position [" + i + "][" + j + "]: " );
			Arr[i][j]= sc.nextInt();
		}
	}
	System.out.println("\n Address Of an Array ::: ");
	 int arrayHashCode = System.identityHashCode(Arr[5]);
     System.out.println("Identity Hash Code of Array: " + arrayHashCode);
				
	
	
	BS2D(Arr);
	System.out.println("\n 2D Array is (Matrix form) :::");
	for(int i=0;i<rows;i++) {
		for(int j = 0; j < cols; j++) {
			System.out.print(Arr[i][j]+ "\t" );
			
		
	 }
		System.out.println();
	}
	
	
	
  }
}
