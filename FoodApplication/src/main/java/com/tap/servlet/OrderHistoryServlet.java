package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAOimplements.OrderDAOimplements;
import com.tap.model.Order;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/orderHistory")
public class OrderHistoryServlet extends HttpServlet {

    private OrderDAOimplements orderDAO = new OrderDAOimplements();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        // ✅ if not logged in
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        // ✅ THIS LINE FIXES EVERYTHING
        List<Order> orders =
                orderDAO.getOrdersByUserId(user.getUserId());

        req.setAttribute("orders", orders);

        RequestDispatcher rd =
                req.getRequestDispatcher("orderHistory.jsp");
        rd.forward(req, resp);
    }
}
