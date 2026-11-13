import java.util.Scanner;

public class ForStructure2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int n, inOut, in = 0, out = 0;

		System.out.print("Choose a number: ");
		n = sc.nextInt();

		for (int c = 1; c <= n; c++) {
			inOut = sc.nextInt();
			if (inOut >= 10 && inOut <= 20) {
				in += +1;
			} else {
				out += +1;
			}

		}
		System.out.println();
		System.out.println(in + " in");
		System.out.println(out + " out");

		sc.close();
	}

}
