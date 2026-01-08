package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAOimplements.MenuDAOimplements;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String restId = req.getParameter("restaurantId");

        // ✅ SAFETY CHECK (ADDED)
        if (restId == null || restId.equals("null")) {
            resp.sendRedirect(req.getContextPath() + "/restaurant.jsp");
            return;
        }

        int restaurantId = Integer.parseInt(restId);

        MenuDAOimplements menuDAO = new MenuDAOimplements();
        List<Menu> allMenusByRestaurant =
                menuDAO.getAllMenusByRestaurant(restaurantId);
        

        req.setAttribute("allMenusByRestaurant", allMenusByRestaurant);
        RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
        rd.forward(req, resp);
    }
}
