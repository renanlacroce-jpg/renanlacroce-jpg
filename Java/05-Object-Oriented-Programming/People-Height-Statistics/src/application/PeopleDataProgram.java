/**
 * Registers people's heights and genders
 * and calculates statistical information.
 */


package application;

import java.util.Locale;
import java.util.Scanner;

import entitiesP1.PeopleDate;

public class PeopleDataProgram {
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("How many people will you register? ");
		int n = sc.nextInt();
		
		PeopleDate[] peopleDate = new PeopleDate[n];
		
		char gen;
		double height;
		int mens = 0;
		double heightF = 0;
		for (int i=0; i<n; i++) {
			System.out.println();
			
			System.out.printf("%da People's height: ", i + 1);
			height = sc.nextDouble();
			
			System.out.print("people's gende (M/F): ");
			gen = sc.next().charAt(0);
			
			peopleDate[i] = new PeopleDate(gen, height);
			
			if (peopleDate[i].isMale()) {
				mens ++;
			}
			
			if (peopleDate[i].isFemale()) {
				heightF += peopleDate[i].getheight();
			}
			
			
		}
		
		double minHeight = peopleDate[0].getheight();
		double maxHeight = peopleDate[0].getheight();
		for (int i=0; i<n; i++) {
			if (peopleDate[i].getheight() < minHeight) { 
			minHeight = peopleDate[i].getheight();
			}
			if (peopleDate[i].getheight() > maxHeight) { 
				maxHeight = peopleDate[i].getheight();
			}
		}
		double avgF = heightF / (n - mens);
		
		System.out.println("Shortest height: " + minHeight);
		System.out.println("Maximum height: " + maxHeight);
		System.out.printf("Average height of Women: %.2f", avgF);
		System.out.println("Number of men: " + mens);
		
		
		sc.close();
	}

}
