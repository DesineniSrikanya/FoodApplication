package com.tap.servlet;

import java.io.IOException;

import com.tap.DAOimplements.UserDAOimplements;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/loginUser")
public class LoginServlet extends HttpServlet {

    private UserDAOimplements userDAO = new UserDAOimplements();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.sendRedirect(req.getContextPath() + "/login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        HttpSession session = req.getSession();
        Integer count = (Integer) session.getAttribute("count");
        if (count == null) count = 3;

        User user = userDAO.getUserByEmail(email);

        // ✅ LOGIN SUCCESS
        if (user != null && user.getPassword().equals(password)) {

            session.setAttribute("user", user);
            session.removeAttribute("count");

            Integer rid = (Integer) session.getAttribute("oldRestaurantId");

            // ✅ IMPORTANT FIX (ADDED)
            if (rid != null) {
                resp.sendRedirect(req.getContextPath() + "/menu?restaurantId=" + rid);
            } else {
                resp.sendRedirect(req.getContextPath() + "/home.jsp");
            }
            return;
        }

        // ❌ WRONG PASSWORD
        else if (user != null && count > 1) {
            count--;
            session.setAttribute("count", count);
            req.setAttribute("error", "Invalid password. " + count + " attempts left.");
            RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
            rd.forward(req, resp);
        }

        // ❌ ACCOUNT BLOCKED
        else if (user != null) {
            req.setAttribute("error", "Account blocked. Contact admin.");
            RequestDispatcher rd = req.getRequestDispatcher("login.jsp");
            rd.forward(req, resp);
        }

        // ❌ USER NOT FOUND
        else {
            req.setAttribute("error", "User not found. Please register first.");
            RequestDispatcher rd = req.getRequestDispatcher("register.jsp");
            rd.forward(req, resp);
        }
    }
}
