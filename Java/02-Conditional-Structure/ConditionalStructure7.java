import java.util.Locale;
import java.util.Scanner;

public class ConditionalStructure7 {
	
	public static void main (String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double X,Y;
		
		System.out.print("First value: ");
	    X = sc.nextDouble();
	    System.out.print("Second value: ");
	    Y = sc.nextDouble();
	    
	    if (Y > 0 && X > 0) {
	    	System.out.println("Q1");
	    }
	    else if (X < 0 && Y > 0) {
	    	System.out.println("Q2");
	    }
	    else if (Y < 0 && X <0) {
	    	System.out.println("Q3");
	    }
	    else if (X > 0 && Y < 0) {
	    	System.out.println("Q4");
	    }
	    else if (X == 0 && Y != 0 ) {
	    	System.out.println("Y-axis");
	    }
	    else if ( X != 0 && Y == 0) {
	    	System.out.println("X-axis");
	    }
	    else if (X == 0 && Y == 0) {
	    	System.out.println("Origem");
	    }
	    
	    sc.close();
	}

}
