package com.tap.main;

import java.util.List;
import java.util.Scanner;

import com.tap.DAOimplements.OrderItemDAOimplements;
import com.tap.model.OrderItem;

public class OrderItemMain {
	
	
public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		OrderItemDAOimplements oid = new OrderItemDAOimplements();
		
		//ADD//

		System.out.println("Enter Order ID:");
		int orderId = sc.nextInt();

		System.out.println("Enter Menu ID:");
		int menuId = sc.nextInt();

		System.out.println("Enter Total Amount:");
		double totalAmount = sc.nextDouble();
		System.out.println("Enter the quantity");
		int quantity=sc.nextInt();

		OrderItem orderItem = new OrderItem(0, orderId, menuId, totalAmount,quantity);
		oid.addOrderItem(orderItem);

		System.out.println("OrderItem Inserted ");
		
		//GET//

		System.out.println("Enter OrderItem ID to fetch:");
		int id = sc.nextInt();
		OrderItem o = oid.getOrderItem(id);
		System.out.println(o);
		
		//UPDATE//
		
		System.out.println("Enter OrderItem ID to update:");
		int updateId = sc.nextInt();

		OrderItem orderItemUpdate = oid.getOrderItem(updateId);

		System.out.println("Enter new Order ID:");
		orderItemUpdate.setOrderId(sc.nextInt());

		System.out.println("Enter new Menu ID:");
		orderItemUpdate.setMenuId(sc.nextInt());

		System.out.println("Enter new Total Amount:");
		orderItemUpdate.setTotalAmount(sc.nextDouble());

		oid.updateOrderItem(orderItemUpdate);
		System.out.println("OrderItem Updated ");
		
		//GET_ALL//
		

		List<OrderItem> allItems = oid.getAllOrderItems();
		for(OrderItem item : allItems) {
		    System.out.println(item);
		}
		
		//DELETE//
		
		System.out.println("Enter OrderItem ID to delete:");
		int deleteId = sc.nextInt();
		oid.deleteOrderItem(deleteId);
		System.out.println("OrderItem Deleted ");
		
         sc.close();
   }

}
