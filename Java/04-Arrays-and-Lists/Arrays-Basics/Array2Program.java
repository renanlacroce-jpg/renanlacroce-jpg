package application;

import java.util.Locale;
import java.util.Scanner;

public class array2Program {
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int n;
		
		System.out.print("How many numbers will you type? ");
		n = sc.nextInt();
		
		double[] vect = new double[n];
		for (int i=0; i<n; i++) {
			System.out.print(i + 1 + "o Enter number: ");
			vect[i] = sc.nextDouble();
		}
		
		System.out.println();
		System.out.print("Values: ");
		for (int i=0; i<n; i++) {
			System.out.printf("%.1f ", vect[i]);
			
		}
		
		double sum = 0;
		for (int i=0; i<n; i++) {
			sum += vect[i];
		}
		
		System.out.println();
		double avg = sum / n;
		System.out.printf("Sum: %.2f%n", sum);
		System.out.printf("Average: %.2f%n", avg);
		
		
		sc.close();
	}

}
