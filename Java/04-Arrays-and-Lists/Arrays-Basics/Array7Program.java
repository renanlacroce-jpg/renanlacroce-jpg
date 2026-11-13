package application;

import java.util.Locale;
import java.util.Scanner;

public class Array7Program {
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("How many elements will the array have?  ");
		int n = sc.nextInt();
		
		double[] vect = new double[n];
		
		for (int i=0; i<n; i++) {
			System.out.print("Enter a number: ");
			vect[i] = sc.nextDouble();
		}
		
		double sum = 0;
		
		for (int i=0; i<n; i++) {
			sum += vect[i]; 
		}
		
		double avg = sum / n;
		System.out.printf("\nAverage of the array: %.3f%n", avg);
		
		System.out.println("Elements below the average: ");
		for (int i=0; i<n; i++) {
			if (vect[i] < avg) {
				System.out.printf("%.1f%n", vect[i]);
			}
		}
		
		sc.close();
	}

}
