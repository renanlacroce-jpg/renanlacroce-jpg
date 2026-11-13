import java.util.Scanner;

public class ForStructure7 {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int x = sc.nextInt();
		
		for (int c = 1; c <= x; c++) {
			double q = Math.pow(c, 2);
			double cc = Math.pow(c, 3);
			System.out.printf("%d %.0f %.0f%n", c, q, cc);
			
		}
		
		sc.close();
	}

}
