import java.util.Scanner;

public class WhileStructure3 {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		int X, Y;
		
		System.out.print("Choose the first number: ");
		X = sc.nextInt();
		System.out.print("Choose the second number: ");
		Y = sc.nextInt();
		
		while (X != 0 && Y != 0) {
			if (X > 0 && Y > 0) {
				System.out.println();
				System.out.println("First");
				
			}
			else if (X < 0 && Y > 0) {
				System.out.println();
				System.out.println("Second");
			}
			else if (X < 0 && Y < 0) {
				System.out.println();
				System.out.println("Third");
			}
			else if (X > 0 && Y < 0) {
				System.out.println();
				System.out.println("Fourth");
			}
			
			System.out.println();
			System.out.print("Choose the first number: ");
			X = sc.nextInt();
			System.out.print("Choose the second number: ");
			Y = sc.nextInt();
			
		}
		sc.close();
	}
}
