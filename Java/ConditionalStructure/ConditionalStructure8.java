// Calculates the income tax based on progress tax brackets and display the total amount to be paid.

import java.util.Scanner;

public class ConditionalStructure8 {
	
	public static void main (String [] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double income, tax, tax2, tax3, incomeTax;
		
		System.out.print("Income: ");
		income = sc.nextDouble();
		
		if (income <= 2000.00) {
			System.out.println("Exempt");
		}
		else if (income <= 3000.00) {
			tax = (income - 2000.00) / 100 * 8;
			incomeTax = tax;
			System.out.printf("R$ %.2f%n", incomeTax);
		}
		else if (income <= 4500.00) {
			tax = (3000.00 - 2000.00) / 100 * 8;
			tax2 = (income - 3000.00) / 100 * 18;
			incomeTax = tax + tax2;
			System.out.printf("R$ %.2f%n", incomeTax);
		}
		else {
			tax = (3000.00 - 2000.00) / 100 * 8;
			tax2 = (4500.00 - 3000.00) / 100 * 18;
			tax3 = (income - 4500.00) / 100 * 28;
			incomeTax = tax + tax2 + tax3;
			System.out.printf("R$ %.2f%n", incomeTax);
		}
		
		
		sc.close();
	}

}
