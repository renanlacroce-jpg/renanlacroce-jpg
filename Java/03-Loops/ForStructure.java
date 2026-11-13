import java.util.Scanner;

public class ForStructure {
	
	public static void main(String[] args) {
	
	Scanner sc = new Scanner (System.in);
	
	int x, odd;
	
	System.out.print("Choose a number: ");
	x = sc.nextInt();
	
	for (int c = 1; c <= x; c++) {
		if ( c % 2 != 0 ) {
			odd = c;
			System.out.println(odd);
		}
		
		
	}
	
	sc.close();
	
	}	

}
