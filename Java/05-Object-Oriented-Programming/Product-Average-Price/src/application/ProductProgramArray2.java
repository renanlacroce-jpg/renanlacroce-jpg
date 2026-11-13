/**
 * Calculates the average price of registered products.
 *
 * Stores product objects in an array and retrieves
 * their prices to calculate the arithmetic mean.
 */




package application;

import java.util.Locale;
import java.util.Scanner;

import entitiesP1.ProductArray2;

public class ProductProgramArray2 {
	
	public static void main (String [] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		ProductArray2[] vect = new ProductArray2[n];
		
		for (int i=0; i<n; i++) {
			sc.nextLine();
			String name = sc.nextLine();
			double price = sc.nextDouble();
			vect[i] = new ProductArray2(name, price);
		}
		
		double sum = 0.0;
		for (int i=0; i<n; i++) {
			sum += vect[i].getPrice();
		}
		double avg = sum/n;
		
		System.out.printf("AVERAGE PRICE = %.2f%n", avg);
		
		
		
		sc.close();
	}

}
