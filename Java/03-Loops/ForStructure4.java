import java.util.Scanner;

public class ForStructure4 {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int x, n1, n2;
		
		System.out.print("Choose a number:");
		x = sc.nextInt();
		
		for (int c = 1; c <= x; c++) {
			
			n1 = sc.nextInt();
			n2 = sc.nextInt();
			
			if (n2 == 0) {
				System.out.println("Divisao impossivel");
			
			}
			else {
				double div = (double) n1 / n2;
				System.out.printf("%.1f%n", div);
			}
			
		}
		sc.close();
	}

}
