package sorting;
import java.util.*;
public class SumSerise {
	
	public static int sumOfSeries(int n) {
		return (n*(n + 1)) / 2;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("plz Enter the number you want the sum of series:   ");	
		int n = sc.nextInt();
		int sum = sumOfSeries(n);
		System.out.println(sum);
		sc.close();
			}

}
