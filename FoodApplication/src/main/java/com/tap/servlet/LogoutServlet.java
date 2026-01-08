package com.tap.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session != null) {
            // ✅ remove user-related session data only
            session.removeAttribute("loggedUser");
            session.removeAttribute("cart");
            session.removeAttribute("oldRestaurantId");
            session.removeAttribute("lastOrderId");

            // OR (recommended & simple)
            session.invalidate(); // ✅ ends session safely
        }

        // ✅ redirect to home page after logout
        resp.sendRedirect(req.getContextPath() + "/home.jsp");
    }
}
