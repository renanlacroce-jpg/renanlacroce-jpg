import java.util.Scanner;

public class StringFunctions {
	
	public static void main (String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		String original = "abcd efgh  IJKM abcd RSTU vxzw";
		
		String s01 = original.toLowerCase();
		String s02 = original.toUpperCase();
		String s03 = original.trim();
		String s04 = original.substring(2);
		String s05 = original.substring(2, 9);
		String s06 = original.replace('a', 'x');
		int j = original.indexOf("bc");
		int k = original.lastIndexOf("bc");
		
		System.out.println("Original: " + original);
		System.out.println("toLowerCase: " + s01);
		System.out.println("toUpperCase: " + s02);
		System.out.println("trim: - " + s03 + " -");
		System.out.println("substring: " + s04);
		System.out.println("substring(2, 9): " + s05);
		System.out.println("replace: " + s06);
		System.out.println("Index of 'bc': " + j);
		System.out.println("last Index Of 'bc': " + k);
		
		sc.close();
	}

}
