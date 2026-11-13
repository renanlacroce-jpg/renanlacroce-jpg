/**
 * Reads a set of integers into an array
 * and displays only the negative values.
 */

package application;

import java.util.Locale;
import java.util.Scanner;

public class ExerciseArrayP1 {
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		
		
		System.out.print("How many numbers will you type? ");
		int n = sc.nextInt();
		int[] vect = new int[n];
		
		for (int i=0; i<n; i++) {
			System.out.print("Typed a number: ");
			vect[i] = sc.nextInt();
		}

		System.out.println("NEGATIVE: ");
		
		for (int i=0; i<n; i++) {
			if (vect[i] < 0) {
				System.out.println(vect[i]);
			}
		}

		
		
		sc.close();
		
		
	}
	

}
