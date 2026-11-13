/**
 * Provides methods for calculating circle circumference
 * and sphere volume using the mathematical constant PI.
 */


package application;

import java.util.Locale;
import java.util.Scanner;

import entitiesP1.ProgramP1Calculator;

public class ProgramP1 {
	
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		ProgramP1Calculator calc = new ProgramP1Calculator();
		
		System.out.println("Enter radius: ");
		double radius = sc.nextDouble();
		
		double c = calc.circumference(radius);
		
		double v = calc.volume(radius);
		
		System.out.printf("Circumference: %.2f%n", c);
		System.out.printf("Volume: %.2f%n", v);
		System.out.printf("PI value: %.2f%n", calc.PI);
		
		sc.close();
		
	}
	
	

}
