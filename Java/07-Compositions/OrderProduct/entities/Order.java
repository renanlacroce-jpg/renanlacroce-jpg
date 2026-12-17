package entities;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import entities.enums.OrderStatus;

public class Order {
	
	private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	private static SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
	
	private Date moment;
	private OrderStatus status;
	private Client client;
	private List<OrderItem> orderItems = new ArrayList<>();
	
	public Order() {
		
	}
	
	public Order(Date moment, OrderStatus status, Client client) {
		this.moment = moment;
		this.status = status;
		this.client = client;
	}
	
	public double total() {
		double sum = 0.0;
		
		for (OrderItem item : orderItems) {
			sum += item.subTotal();
		}
		
		return sum;
	}
	
	public Order(OrderStatus status) {
		this.status = status;
	}
	
	public Date getMoment() {
		return moment;	
	}
	
	public void setMoment(Date moment) {
		this.moment = moment;
	}
	
	public OrderStatus getOrderStatus () {
		return status;
	}
	
	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public List<OrderItem> getOrderItems() {
		return orderItems;
	}
	
	public Client getClient() {
		return client;
	}
	
	public void setClient(Client client) {
		this.client = client;
	}
	
	public void addOrderItem(OrderItem item) {
		orderItems.add(item);
	}
	
	public void removeOrderItem(OrderItem item) {
		orderItems.remove(item);
	}
	
	@Override
	
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("\nORDER SUMMARY");
		sb.append("\nOrder moment: ");
		sb.append(sdf.format(moment));
		sb.append("\nOrder status: ");
		sb.append(status);
		sb.append("\nCLient: ");
		sb.append(client.getName());
		sb.append(" (");
		sb.append(sdf2.format(client.getBirthDate()));
		sb.append(") - ");
		sb.append(client.getEmail());
		sb.append("\nOrder items:\n");
		for (OrderItem item : orderItems) {
			sb.append(item);
			sb.append("\n");
		}
		
		sb.append("Total price: $");
		sb.append(String.format("%.2f", total()));
		return sb.toString();
	}
	

}
