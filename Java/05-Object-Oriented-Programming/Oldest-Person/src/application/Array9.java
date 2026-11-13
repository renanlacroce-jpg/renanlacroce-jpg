package application;

import java.util.Locale;
import java.util.Scanner;

import entitiesP1.PersonArray9;

public class Array9 {
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		
		
		System.out.print("How many people will you register? ");
		int n = sc.nextInt();
		sc.nextLine();
		PersonArray9[] person = new PersonArray9[n];
		
		for (int i=0; i<n; i++) {
			System.out.println();
			System.out.println((i + 1) + "o person's data: ");
			
			System.out.print("Name: ");
			String name = sc.nextLine();
			
			System.out.print("Age: ");
			int age = sc.nextInt();
			sc.nextLine();
			
			person[i] = new PersonArray9(name, age);
		}
		
		int older = person[0].getAge();
		String oldestName = person[0].getName();
		
		for (int i=1; i<n; i++) {
			if (person[i].getAge() > older) {
				older = person[i].getAge();
				oldestName = person[i].getName();
			}
		}
		System.out.println("\nOldest person: " + oldestName);
	
		sc.close();
	}

}
