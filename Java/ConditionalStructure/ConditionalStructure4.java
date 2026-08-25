import java.util.Scanner;

public class ConditionalStructure4 {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner (System.in);
		
		int Start, GameOver, time;
		
		System.out.print("Started the game at ");
		Start = sc.nextInt();
		System.out.print("Finished the game at ");
		GameOver = sc.nextInt();
		
		if (Start < GameOver ) {
			time = GameOver - Start;
		}
		else {
			time = 24 - Start + GameOver;
		}
		
		System.out.println("The game lasted " + time + "hours");
		  
		
		
		sc.close();
	}

}
