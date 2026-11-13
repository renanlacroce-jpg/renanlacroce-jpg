

import java.util.Scanner;

public class WhileStructure {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		int pass;
		
		System.out.print("What's the password ? ");
		pass = sc.nextInt();
		
		while ( pass != 2027) {
			System.out.print("Invalid password, type again: ");
			pass = sc.nextInt();
			
		}
		System.out.println(" Valided password.");
		
		sc.close();
	}

}
