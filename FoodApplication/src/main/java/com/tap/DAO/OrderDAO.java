package com.tap.DAO;

import java.util.List;

import com.tap.model.Order;

public interface OrderDAO {
	int addOrder(Order o);
    Order getOrder(int id);
    void updateOrder(Order o);
    void deleteOrder(int id);
    List<Order> getAllOrders();
    List<Order> getOrdersByUserId(int userId);

}
