import java.util.Locale;
import java.util.Scanner;

public class ForStructure3 {
	
	public static void main(String [] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		int x;
		double test,test2, test3, sum;
		
		System.out.print("Choose the number of cases: ");
		x = sc.nextInt();
		
	
		for (int c = 1; c <= x; c++) {
			test = sc.nextDouble();
			test2 = sc.nextDouble();
			test3 = sc.nextDouble();
			sum = ((test * 2) + (test2 * 3) + (test3 * 5)) / 10;
			System.out.printf("%.1f%n", sum);
			
		}
		
		sc.close();
	}
	

}
