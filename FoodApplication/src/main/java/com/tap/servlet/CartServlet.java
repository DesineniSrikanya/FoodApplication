package com.tap.servlet;

import java.io.IOException;

import com.tap.DAOimplements.MenuDAOimplements;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet{
	
	 @Override
	    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	        HttpSession session = req.getSession();
	        Cart cart = (Cart) session.getAttribute("cart");
	        Integer oldRestaurantId = (Integer) session.getAttribute("oldRestaurantId"); // fixed case

	        int restaurantId = 0;
	        try {
	            restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
	        } catch (NumberFormatException e) {
	            restaurantId = 0; // default if parameter missing or invalid
	        }

	        // Only reset cart if null or restaurant changed
	        if (cart == null || (oldRestaurantId != null && oldRestaurantId != restaurantId)) {
	            cart = new Cart();
	            session.setAttribute("cart", cart);
	            session.setAttribute("oldRestaurantId", restaurantId);
	        } else if (cart == null) { // if cart null but oldRestaurantId null
	            cart = new Cart();
	            session.setAttribute("cart", cart);
	            session.setAttribute("oldRestaurantId", restaurantId);
	        }

	        String action = req.getParameter("action");

	        if (action != null) {
	            if (action.equals("add")) {
	                addItemToCart(req, cart);
	            } else if (action.equals("update")) {
	                updateItemOfCart(req, cart);
	            } else if (action.equals("remove")) {
	                removeItemFromCart(req, cart);
	            }
	        }

	        resp.sendRedirect("cart.jsp");
	    }

	    // --- Keep your original add/update/remove methods unchanged ---
	    private void addItemToCart(HttpServletRequest req, Cart cart) {

	        int itemId = Integer.parseInt(req.getParameter("itemId"));
	        int quantity = Integer.parseInt(req.getParameter("quantity"));

	        MenuDAOimplements menuDAOimplements = new MenuDAOimplements();
	        Menu menu = menuDAOimplements.getMenu(itemId);
	        String itemName = menu.getItemName();
	        double itemPrice = menu.getPrice();

	        CartItem cartItem = new CartItem(itemId, itemName, quantity, itemPrice);
	        cart.addItem(cartItem);
	    }

	    private void updateItemOfCart(HttpServletRequest req, Cart cart) {

	        int itemId = Integer.parseInt(req.getParameter("itemId"));
	        int quantity = Integer.parseInt(req.getParameter("quantity"));

	        cart.updateItem(itemId, quantity);
	    }

	    private void removeItemFromCart(HttpServletRequest req, Cart cart) {

	        int itemId = Integer.parseInt(req.getParameter("itemId"));
	        cart.removeItem(itemId);
	    }

}
