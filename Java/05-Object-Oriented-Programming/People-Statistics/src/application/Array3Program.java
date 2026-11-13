package application;

import java.util.Locale;
import java.util.Scanner;

import entitiesP1.Array3;

public class Array3Program {
	
	public static void main (String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("How many people will you type? ");
		int n = sc.nextInt();
		Array3[] array3 = new Array3[n];
		sc.nextLine();
		
		for (int i=0; i<n; i++) {
			System.out.print( i + 1 + "o Name: ");
			String name = sc.nextLine();
			System.out.print("Age: ");
			int age = sc.nextInt();
			System.out.print("Height: ");
			double height = sc.nextDouble();
			array3[i] = new Array3(name, age, height);
			sc.nextLine();
			
		}
		double sum = 0;
		int under16 = 0;
		for (int i=0; i<n; i++) {
			sum += array3[i].getHeight();
			if (array3[i].getAge() < 16) {
				under16 += 1;
			}
			
		}
		double avgHeight = sum / n;
		System.out.printf("Average height: %.2f%n", avgHeight);
		double percPeople = (double) under16 / n * 100;
		System.out.printf("People under 16 years old: %.1f%n", percPeople);
		for (int i=0; i<n; i++) {
			if (array3[i].getAge() < 16) {
				System.out.println(array3[i].getName());
				
				
			}
			
			}
		
		sc.close();
		
		}
		
		
	}


