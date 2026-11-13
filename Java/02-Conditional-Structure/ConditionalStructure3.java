import java.util.Scanner;


public class ConditionalStructure3 {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		int A, B;
		
		System.out.print("Choose the first number: ");
		A = sc.nextInt();
		System.out.print("Choose the second number: ");
		B = sc.nextInt();
		
		if (A % B == 0  ||  B % A == 0) {
			System.out.println("These numbers are multiples");
		}
		else {
			System.out.println("These numbers aren't multiples");
		}
		
		sc.close();
		
	}

}
