package application;

import java.util.Locale;
import java.util.Scanner;

public class Array5Program {
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("How many numbers will you type? ");
		int n = sc.nextInt();
		
		double[] vect = new double[n];
		for (int i=0; i<n; i++) {
			System.out.print("Type a number: ");
			vect[i] = sc.nextDouble();
		}
		double bigger = vect[0];
		int pos = 0;
		for (int i=1; i<n; i++) {
			if( vect[i] > bigger ) {
				bigger = vect[i];
				pos = i;
			}
			
		}
		
		System.out.printf("\nBiggest value: %.1f%n", bigger);
		System.out.println("position of the biggest value: " + pos);
		
		sc.close();
	}

}
