/**
 * Calculates an employee's net salary after taxes
 * and applies a percentage-based salary increase.
 */

package application;

import java.util.Locale;
import java.util.Scanner;

import entitiesP1.Employee;

public class EmployeeProgram {
	
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		
		Employee employee = new Employee();
		
		System.out.print("Employee: ");
		employee.name = sc.nextLine();
		System.out.print("Gross Salary: ");
		employee.grossSalary = sc.nextDouble();
		System.out.print("Tax: ");
		employee.tax = sc.nextDouble();
		
		System.out.println();
		System.out.print("Employee: " + employee.name);
		System.out.printf(", $ %.2f%n", employee.netSalary());
		
		System.out.println();
		System.out.print("Which percentage to increase salary? ");
		double isTax = sc.nextDouble();
		employee.IncreaseSalary(isTax); 
		
		System.out.print("Updated data: " + employee.name);
		System.out.print(", $ " + employee.netSalary());
		
		sc.close();
		
		
		
	}

}
