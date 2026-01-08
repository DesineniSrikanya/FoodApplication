package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAOimplements.OrderDAOimplements;
import com.tap.DAOimplements.OrderItemDAOimplements;
import com.tap.model.Order;
import com.tap.model.OrderItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/OrderConfirmationServlet")
public class OrderConfirmationServlet extends HttpServlet{
	
	private static final long serialVersionUID = 1L;

    OrderDAOimplements orderDAO = new OrderDAOimplements();
    OrderItemDAOimplements orderItemDAO = new OrderItemDAOimplements();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // Get the orderId from session (or request parameter if you pass it)
        Integer orderId = (Integer) session.getAttribute("orderId");
        if (orderId == null) {
            String idParam = request.getParameter("orderId");
            if (idParam != null) {
                orderId = Integer.parseInt(idParam);
            }
        }

        if (orderId == null) {
            // No orderId found, redirect to menu page
            response.sendRedirect("menu.jsp");
            return;
        }

        // Fetch order and order items
        Order order = orderDAO.getOrderById(orderId);
        List<OrderItem> items = orderItemDAO.getItemsByOrderId(orderId);

        // Pass to JSP
        request.setAttribute("order", order);
        request.setAttribute("items", items);

        // Clear cart session after confirming
        session.removeAttribute("cart");

        request.getRequestDispatcher("orderConfirmation.jsp").forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

}
