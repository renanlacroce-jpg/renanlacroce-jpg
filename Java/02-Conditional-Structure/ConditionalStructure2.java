import java.util.Scanner;

public class ConditionalStructure2 {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		int A;
		
		System.out.print("Choose a number: ");
		A = sc.nextInt();
		
		if (A % 2 == 0 ) {
			System.out.println("par");
		}
		else {
			System.out.println("impar");
		}
		
		
		sc.close();
	}

}
 