package com.tap.DAO;

import java.util.List;

import com.tap.model.OrderItem;

public interface OrderItemDAO {
	
	void addOrderItem(OrderItem o);
    OrderItem getOrderItem(int id);
    void updateOrderItem(OrderItem o);
    void deleteOrderItem(int id);
    List<OrderItem> getAllOrderItems();

}
