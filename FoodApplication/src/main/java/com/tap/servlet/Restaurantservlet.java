package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.DAOimplements.RestaurantDAOimplements;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurant")
public class Restaurantservlet extends HttpServlet {

    private RestaurantDAOimplements restaurantDao;

    @Override
    public void init() throws ServletException {
        restaurantDao = new RestaurantDAOimplements();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Restaurant> allRestaurants = restaurantDao.getAllRestaurants();

        // Debug (optional)
        if (allRestaurants != null) {
            for (Restaurant r : allRestaurants) {
                System.out.println(r);
            }
        }

        req.setAttribute("allRestaurants", allRestaurants);

        RequestDispatcher rd = req.getRequestDispatcher("restaurant.jsp");
        rd.forward(req, resp);
    }
}
