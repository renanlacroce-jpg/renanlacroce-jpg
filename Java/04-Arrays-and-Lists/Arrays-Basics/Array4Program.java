package application;

import java.util.Locale;
import java.util.Scanner;

public class array4Program {
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int n;
		System.out.print("How many numbers will you type? " );
		n = sc.nextInt();
		
		int[] vect = new int[n];
		for (int i=0; i<n; i++) {
			System.out.print(i + 1 + " Enter a number: ");
			vect[i] = sc.nextInt();
		}
		
		System.out.println("\nEVEN NUMBERS: ");
		int numberOfEven = 0;
		for (int i=0; i<n; i++) {
			if ( vect[i] % 2 == 0) {
				System.out.print(vect[i] + " ");
				numberOfEven ++;
			}
		}
		
		System.out.print("\nNumber of even numbers: " + numberOfEven);
		
		
		
		sc.close();
	}

}
