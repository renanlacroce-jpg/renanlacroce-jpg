import java.util.Scanner;


public class ConditionalStructure5 {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int code, quantity;
		double HotDog = 4.00, BurgerSalad = 4.50, PlainToast = 2.00, SoftDrink = 1.50, BaconBurguer = 5.00;
		double total;
		
		System.out.println("CODE          SPECIFICATIONS          PRICE");
		
		System.out.println();
		
		System.out.printf("  1            Hot Dog                R$ %.2f%n", HotDog);
		System.out.printf("  2            Salad Cheeseburger     R$ %.2f%n", BurgerSalad);
		System.out.printf("  3            Bacon Cheeseburger     R$ %.2f%n", BaconBurguer);
		System.out.printf("  4            Plain Toast            R$ %.2f%n", PlainToast);
		System.out.printf("  5            Soft Drink             R$ %.2f%n", SoftDrink);
		
		System.out.println();
		
		System.out.print("CODE: ");
		code = sc.nextInt();
		
		System.out.print("Quantity: ");
		quantity = sc.nextInt();
		
		System.out.println();
		
		if ( code == 1) {
			total = HotDog * quantity;
			System.out.printf("Total : R$ %.2f%n", total);
		}
		else if (code == 2) {
			total = BurgerSalad * quantity;
			System.out.printf("Total : R$ %.2f%n", total);
		}
		else if (code == 3) {
			total = BaconBurguer * quantity;
			System.out.printf("Total : R$ %.2f%n", total);
		}
		else if (code == 4) {
			total = PlainToast * quantity;
			System.out.printf("Total : R$ %.2f%n", total);
		}
		else if (code == 5) {
			total = SoftDrink * quantity;
			System.out.printf("Total : R$ %.2f%n", total);
		}
		else {
			System.out.println("Invalid code");
		}

		
		sc.close();
	}

}
