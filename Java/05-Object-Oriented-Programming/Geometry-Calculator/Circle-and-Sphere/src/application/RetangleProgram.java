/**
 * Calculates the area, perimeter, and diagonal
 * of a rectangle based on its width and height.
 */


package application;

import java.util.Locale;
import java.util.Scanner;

import entitiesP1.Rectangle;

public class RetangleProgram {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		
		Rectangle rectangle = new Rectangle();
		
		
		System.out.print("Enter rectangle width: ");
		rectangle.width = sc.nextDouble();
		System.out.print("Enter rectangle height: ");
		rectangle.height = sc.nextDouble();
		
		System.out.println();
		System.out.println("Area: " + rectangle.area());
		
		System.out.println();
		System.out.println("Perimeter: " + rectangle.perimeter());
		
		System.out.println();
		System.out.println("Diagonal: " + rectangle.diagonal());
		
		
		sc.close();
	}

}
