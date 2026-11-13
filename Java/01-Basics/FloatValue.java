import java.util.Locale;
import java.util.Scanner;

public class FloatValue {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double A, B, C;
		double AreaTriangle, AreaCircle, AreaTrapezoid, AreaSquare, AreaRectangle;

		System.out.print("Type the value of A: ");
		A = sc.nextDouble();
		System.out.print("Type the value of B: ");
		B = sc.nextDouble();
		System.out.print("Type the value of C: ");
		C = sc.nextDouble();

		System.out.println();

		AreaTriangle = A * C / 2;
		AreaCircle = 3.14159 * Math.pow(C, 2);
		AreaTrapezoid = (A + B) * C / 2;
		AreaSquare = Math.pow(B, 2);
		AreaRectangle = A * B;

		System.out.printf("Area triangle: %.3f%n ", AreaTriangle);
		System.out.printf("Area circle: %.3f%n ", AreaCircle);
		System.out.printf("Area trapezoid: %.3f%n ", AreaTrapezoid);
		System.out.printf("Area square: %.3f%n ", AreaSquare);
		System.out.printf("Area rectangle: %.3f%n", AreaRectangle);
		
		sc.close();

	}

}
