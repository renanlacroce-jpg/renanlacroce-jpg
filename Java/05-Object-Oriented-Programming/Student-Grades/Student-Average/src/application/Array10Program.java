package application;

import java.util.Locale;
import java.util.Scanner;

import entitiesP1.Array10;

public class Array10Program {
	
	public static void main(String[]args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("How many students will you register? ");
		int n = sc.nextInt();
		
		Array10[] student = new Array10[n];
		
		String name;
		double firstG;
		double secondG;
		
		
		for(int i=0; i<n; i++) {
			sc.nextLine();
			System.out.print("\nEnter the name: ");
			name = sc.nextLine();
			
			System.out.print("Enter the first grade: ");
			firstG = sc.nextDouble();
			sc.nextLine();
			
			System.out.print("Enter the second grade: ");
			secondG = sc.nextDouble();
			
			student[i] = new Array10(name, firstG, secondG);
		}
		
		
		for (int i=0; i<n; i++) {
			if ((student[i].getFirstG() + student[i].getSecondG()) / 2  >= 6) {
				System.out.println(student[i].getName());
			}
			
		}
		
		sc.close();
	}

}
