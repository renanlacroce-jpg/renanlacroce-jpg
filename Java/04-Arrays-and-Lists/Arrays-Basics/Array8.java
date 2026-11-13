package application;

import java.util.Locale;
import java.util.Scanner;

public class array8 {
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("How many elements will your array have? ");
		int n = sc.nextInt();
		
		int[] vect = new int[n];
		for (int i=0; i<n; i++) {
			System.out.print(i + 1 + "o number: ");
			vect[i] = sc.nextInt();
		}
		
		int sum = 0;
		int cont = 0;
		for (int i=0; i<n; i++) {
			if (vect[i] % 2 == 0) {
				sum += vect[i];
				cont += 1;
			}
			
		}
		
		if (cont >= 1) {
		double avg = (double) sum / cont;
		System.out.printf("Average of the even numbers: %.1f%n", avg);
		} else {
			System.out.println("No even numbers.");
		}
		
		sc.close();
	}

}
