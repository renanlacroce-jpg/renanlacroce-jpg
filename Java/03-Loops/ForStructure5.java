import java.util.Scanner;

public class ForStructure5 {
	
	public static void main (String [] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int x, fact = 1;
		
		System.out.print("Choose a factorial: ");
		x = sc.nextInt();
		
		for (int c = 1; c <= x; c++) {
			fact = fact * c;
			
			
		}
		System.out.println(fact);
		
		sc.close();
		
	}

}


