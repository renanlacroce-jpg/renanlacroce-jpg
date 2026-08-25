import java.util.Scanner;

public class ConditionalStructure {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		
		int A;
		
		System.out.print("Choose a number: ");
		A = sc.nextInt();
		System.out.println(A);
		
		if (A < 0) {
			System.out.println("Negative number.");
		}
			else {
				System.out.println("Positive number.");
			}
		
		sc.close();
			
		}
		
	}

