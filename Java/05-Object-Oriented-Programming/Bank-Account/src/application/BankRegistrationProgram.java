/**
 * Simulates basic bank account operations.
 *
 * Allows users to register an account, make an
 * initial deposit, deposit additional funds,
 * and withdraw money.
 */


package application;

import java.util.Locale;
import java.util.Scanner;

import entitiesP1.BankRegistration;

public class BankRegistrationProgram {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter account number: ");
		int number = sc.nextInt();
		BankRegistration bankRegis = new BankRegistration(number);

		sc.nextLine();

		System.out.print("Enter account holder: ");
		bankRegis.accHolder = sc.nextLine();
		System.out.print("Is there an initial deposit (Y/N)? ");
		bankRegis.deposit = sc.next().charAt(0);

		if (bankRegis.deposit == 'Y') {
			System.out.print("Enter initial deposit: ");
			double initialDeposit = sc.nextDouble();
			bankRegis.addDeposit(initialDeposit);
			System.out.println();
			System.out.println("          ACCOUNT DATA         ");
			System.out.println();
			System.out.println(bankRegis);

		} else {
			System.out.println();
			System.out.println("              UPDATED ACCOUNT DATA            ");
			System.out.println();
			System.out.println(bankRegis);

		}

		System.out.print("Enter a deposit value: ");
		double depositValue = sc.nextDouble();
		bankRegis.addDeposit(depositValue);
		System.out.println();
		System.out.println("            UPDATED ACCOUNT DATA            ");
		System.out.println();
		System.out.println(bankRegis);
		
		System.out.print("Enter a withdraw value: ");
		double withdrawValue = sc.nextDouble();
		bankRegis.removeDeposit(withdrawValue);
		System.out.println();
		System.out.println("            UPDATED ACCOUNT DATA            ");
		System.out.println();
		System.out.println(bankRegis);

		sc.close();
	}

}
