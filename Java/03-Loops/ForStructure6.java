import java.util.Scanner;

public class ForStructure6 {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.print("Choose a number: ");
		int x = sc.nextInt();
		
		for (int c = 1; c <= x; c++) {
			if (x % c == 0) {
				int div = c;
				System.out.println(div);
			}
		}
		
		sc.close();
	}

}
