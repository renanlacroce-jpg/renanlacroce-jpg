

import java.util.Scanner;

public class WhileStructure2 {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		int alcohol = 0, gasoline = 0, diesel = 0,four ;
		
		System.out.println("1 - Alcohol");
		System.out.println("2 - Gasoline");
		System.out.println("3 - Diesel");
		System.out.println();
		System.out.print("Type your preference: ");
		four = sc.nextInt();
		
		while (four != 4) {
			
			if ( four == 1) {
				alcohol = alcohol + 1;
			}
			else if (four == 2) {
				gasoline = gasoline + 1;
			}
			else if (four == 3) {
				diesel = diesel + 1;
			}
			else {
				System.out.print("Invalid number, Type again: ");
			}
			
			four = sc.nextInt();
		}
		
		System.out.printf("Alcohol: %d%n", alcohol);
		System.out.printf("Gasoline: %d%n", gasoline);
		System.out.printf("Diesel: %d%n", diesel);
		System.out.println();
		System.out.println("Thank you very much!");
		
		sc.close();
	}

}
