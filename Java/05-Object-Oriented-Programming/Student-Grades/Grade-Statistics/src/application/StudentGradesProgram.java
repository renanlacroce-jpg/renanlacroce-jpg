 /* Determines whether the student passes or fails
 * and displays the missing points if necessary.
 */


package application;

import java.util.Locale;
import java.util.Scanner;

import entitiesP1.StudentsGrade;

public class StudentGradesProgram {
	
	public static void main(String [] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		StudentsGrade grade = new StudentsGrade();
		
		System.out.print("Name: ");
		grade.name = sc.nextLine();
		
		System.out.println();
		System.out.print("First grade: ");
		grade.fGrade = sc.nextDouble();
		
		while (grade.fGrade > 30) {
			System.out.print("Invalid grade, enter again: ");
			grade.fGrade = sc.nextDouble();
		}
		
		System.out.print("Second grade: ");
		grade.sGrade = sc.nextDouble();
		
		while (grade.sGrade > 35) {
			System.out.print("Invalid grade, enter again: ");
			grade.sGrade = sc.nextDouble();
		}
		
		System.out.print("Third grade: ");
		grade.tGrade = sc.nextDouble();
		
		while (grade.tGrade > 35) {
			System.out.print("Invalid grade, enter again: ");
			grade.tGrade = sc.nextDouble();
		}
		
		System.out.println();
		if (grade.fGrade + grade.sGrade + grade.tGrade > 60) {
		System.out.printf("FINAL GRADE: %.2f%n", grade.FinalGrade());
		System.out.println("PASS");
		
		} else {
			System.out.printf("FINAL GRADE: %.2f%n", grade.FinalGrade());
			System.out.println("FAILED");
			System.out.printf("MISSING %.2f POINTS", grade.missingG());
		}
		
		sc.close();
	}

}
