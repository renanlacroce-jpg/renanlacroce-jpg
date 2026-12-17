package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

public class Program {
	
	public static void main(String[] args) throws ParseException {
		
		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in);
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		
		//Client data
		
		System.out.print("Name: ");
		String name = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.nextLine();
		System.out.print("Birth date: ");
		Date birthDate = sdf.parse(sc.nextLine());
		Client client = new Client(name, email, birthDate);
		System.out.println();
		
		//Order data
		
		System.out.println("ORDER DATA");
		System.out.println();
		Order order = new Order(new Date(), OrderStatus.PROCESSING, client);
		System.out.println("Status: " + order.getOrderStatus());
		System.out.print("How many items to this order? ");
		int quantityItem = sc.nextInt();
		
		
		// Item data
		
		for (int i=0; i<quantityItem; i++) {
			sc.nextLine();
			System.out.println("\nEnter #" + (i+1) + " item data:");
			System.out.print("Product name: ");
			String productName = sc.nextLine();
			System.out.print("Product price: ");
			double productPrice = sc.nextDouble();
			System.out.print("Quantity: ");
			int quantityProduct = sc.nextInt();
			Product product = new Product(productName, productPrice);
			OrderItem item = new OrderItem(quantityProduct, productPrice, product);
			order.addOrderItem(item);
			
		}
		
		// Order summary
		
		System.out.println(order.toString());
		
		
		
		sc.close();
		
	}

}
