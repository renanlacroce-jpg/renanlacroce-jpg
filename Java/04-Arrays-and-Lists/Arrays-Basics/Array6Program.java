package application;

import java.util.Scanner;

public class Array6Program {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		
		
		System.out.println("Choose a number: ");
		int n = sc.nextInt();
		
		int[] a = new int[n];
		int[] b = new int[n];
		
		System.out.println("Enter the numbers for array A: ");
		for (int i=0; i<n; i++) {
			a[i] = sc.nextInt();
		}
		
		System.out.println("Enter the numbers for array B: ");
		for (int i=0; i<n; i++) {
			b[i] = sc.nextInt();
		}
		
		int[] sum = new int[n];
		for (int i=0; i<n; i++) {
			sum[i] = a[i] + b[i];
			
		}
		
		for (int i=0; i<n; i++) {
			System.out.println(sum[i]);
				
		}
		
		sc.close();
	}

}
