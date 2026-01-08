package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.DAOimplements.OrderDAOimplements;
import com.tap.DAOimplements.OrderItemDAOimplements;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet{
	
	// ✅ Redirect GET requests to checkout.jsp
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp)
		        throws ServletException, IOException {

		    resp.sendRedirect(req.getContextPath() + "/cart.jsp");
		}

	    

	    // ✅ Handle POST request
		@Override
		protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		    HttpSession session = req.getSession();
		    Cart cart = (Cart) session.getAttribute("cart");
		    User user = (User) session.getAttribute("user");

		    if(user == null) {
		        resp.sendRedirect(req.getContextPath() + "/loginUser");
		        return;
		    }

		    if(cart == null || cart.getItems().isEmpty()) {
		        resp.sendRedirect(req.getContextPath() + "/cart.jsp");
		        return;
		    }

		    Integer restaurantId = (Integer) session.getAttribute("oldRestaurantId");
		    String address = req.getParameter("address");
		    String paymentMethod = req.getParameter("paymentMethod");

		    Order order = new Order();
		    order.setUserId(user.getUserId());
		    order.setRestaurantId(restaurantId);
		    order.setOrderDate(new Timestamp(System.currentTimeMillis()));
		    order.setAddress(address);
		    order.setStatus("pending");
		    order.setPaymentMode(paymentMethod);

		    // Calculate totalAmount for the order
		    double totalAmount = 0;
		    for(CartItem item : cart.getItems().values()) {
		        totalAmount += item.getQuantity() * item.getPrice();
		    }
		    order.setTotalAmount(totalAmount);

		    OrderDAOimplements orderDAO = new OrderDAOimplements();
		    int orderId = orderDAO.addOrder(order); // Add order first

		    // Add each cart item to OrderItem table
		    OrderItemDAOimplements orderItemDAO = new OrderItemDAOimplements();
		    for(CartItem item : cart.getItems().values()) {
		        OrderItem orderItem = new OrderItem();
		        orderItem.setOrderId(orderId);
		        orderItem.setMenuId(item.getItemId());
		        orderItem.setQuantity(item.getQuantity());                     // ✅ Quantity
		        orderItem.setTotalAmount(item.getQuantity() * item.getPrice()); // ✅ TotalAmount
		        orderItemDAO.addOrderItem(orderItem);
		    }

		    // Clear cart after order
		    session.removeAttribute("cart");
		    session.removeAttribute("oldRestaurantId");
		    session.setAttribute("lastOrderId", orderId);

		    resp.sendRedirect(req.getContextPath() + "/orderConfirmation.jsp");
		}

}
