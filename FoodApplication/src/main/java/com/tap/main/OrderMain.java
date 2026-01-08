package com.tap.main;

import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;

import com.tap.DAOimplements.OrderDAOimplements;
import com.tap.model.Order;

public class OrderMain {
	

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        OrderDAOimplements od = new OrderDAOimplements();

        // ================= ADD =================

        System.out.println("Enter User ID:");
        int userId = sc.nextInt();

        System.out.println("Enter Restaurant ID:");
        int restaurantId = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.println("Enter Order Date (YYYY-MM-DD):");
        String dateStr = sc.nextLine();

        // Convert String -> Timestamp
        Timestamp orderDate = Timestamp.valueOf(dateStr + " 00:00:00");

        System.out.println("Enter Total Amount:");
        double totalAmount = sc.nextDouble();
        sc.nextLine();

        System.out.println("Enter Status:");
        String status = sc.nextLine();

        System.out.println("Enter Payment Mode:");
        String paymentMode = sc.nextLine();

        System.out.println("Enter Address:");
        String address = sc.nextLine();

        Order order = new Order(
                0,
                userId,
                restaurantId,
                orderDate,
                totalAmount,
                status,
                paymentMode,
                address
        );

        od.addOrder(order);
        System.out.println("Order Inserted");

        // ================= GET =================

        System.out.println("Enter Order ID to fetch:");
        int orderId = sc.nextInt();

        Order o = od.getOrder(orderId);
        System.out.println(o);

        // ================= UPDATE =================

        System.out.println("Enter Order ID to update:");
        int updateId = sc.nextInt();
        sc.nextLine();

        Order orderUpdate = od.getOrder(updateId);

        System.out.println("Enter new User ID:");
        orderUpdate.setUserId(sc.nextInt());

        System.out.println("Enter new Restaurant ID:");
        orderUpdate.setRestaurantId(sc.nextInt());
        sc.nextLine();

        System.out.println("Enter new Order Date (YYYY-MM-DD):");
        String newDateStr = sc.nextLine();

        // Convert String -> Timestamp
        orderUpdate.setOrderDate(
                Timestamp.valueOf(newDateStr + " 00:00:00")
        );

        System.out.println("Enter new Total Amount:");
        orderUpdate.setTotalAmount(sc.nextDouble());
        sc.nextLine();

        System.out.println("Enter new Status:");
        orderUpdate.setStatus(sc.nextLine());

        System.out.println("Enter new Payment Mode:");
        orderUpdate.setPaymentMode(sc.nextLine());

        od.updateOrder(orderUpdate);
        System.out.println("Order Updated");

        // ================= GET ALL =================

        List<Order> allOrders = od.getAllOrders();
        for (Order orderItem : allOrders) {
            System.out.println(orderItem);
        }

        // ================= DELETE =================

        System.out.println("Enter Order ID to delete:");
        int deleteId = sc.nextInt();

        od.deleteOrder(deleteId);
        System.out.println("Order Deleted");

        sc.close();
    }

}
