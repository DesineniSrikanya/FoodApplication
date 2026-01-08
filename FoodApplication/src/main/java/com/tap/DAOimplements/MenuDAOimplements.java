package com.tap.DAOimplements;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.MenuDAO;
import com.tap.DBconnection.DBconnection;
import com.tap.model.Menu;

public class MenuDAOimplements implements MenuDAO{
	

	 private String ADD_MENU = "INSERT INTO menu (restaurantId, itemName, description, price, isAvailable, imagePath) VALUES (?, ?, ?, ?, ?, ?)";
	    private String GET_MENU = "SELECT * FROM menu WHERE menuId = ?";
	    private static final String GET_MENUS_BY_RESTAURANT ="SELECT * FROM menu WHERE restaurantId = ?";
	    

	    @Override
	    public void addMenu(Menu m) {
	        Connection connection = DBconnection.getConnection();
	        try {
	            PreparedStatement ps = connection.prepareStatement(ADD_MENU);
	            ps.setInt(1, m.getRestaurantId());
	            ps.setString(2, m.getItemName());
	            ps.setString(3, m.getDescription());
	            ps.setDouble(4, m.getPrice());
	            ps.setBoolean(5, m.isAvailable());
	            ps.setString(6, m.getImagePath());

	            ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public Menu getMenu(int id) {
	        Connection connection = DBconnection.getConnection();
	        Menu m = null;
	        try {
	            PreparedStatement ps = connection.prepareStatement(GET_MENU);
	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                int menuId = rs.getInt("menuId");
	                int restaurantId = rs.getInt("restaurantId");
	                String itemName = rs.getString("itemName");
	                String description = rs.getString("description");
	                double price = rs.getDouble("price");
	                boolean isAvailable = rs.getBoolean("isAvailable");
	                String imagePath = rs.getString("imagePath");

	                m = new Menu(menuId, restaurantId, itemName, description, price, isAvailable, imagePath);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return m;
	    }

	    @Override
	    public void updateMenu(Menu m) {
	        String UPDATE_MENU = "UPDATE menu SET restaurantId=?, itemName=?, description=?, price=?, isAvailable=?, imagePath=? WHERE menuId=?";
	        Connection connection = DBconnection.getConnection();
	        try {
	            PreparedStatement ps = connection.prepareStatement(UPDATE_MENU);
	            ps.setInt(1, m.getRestaurantId());
	            ps.setString(2, m.getItemName());
	            ps.setString(3, m.getDescription());
	            ps.setDouble(4, m.getPrice());
	            ps.setBoolean(5, m.isAvailable());
	            ps.setString(6, m.getImagePath());
	            ps.setInt(7, m.getMenuId());

	            ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void deleteMenu(int id) {
	        String DELETE_MENU = "DELETE FROM menu WHERE menuId=?";
	        Connection connection = DBconnection.getConnection();
	        try {
	            PreparedStatement ps = connection.prepareStatement(DELETE_MENU);
	            ps.setInt(1, id);
	            ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public List<Menu> getAllMenusByRestaurant(int restaurantId) {
	        List<Menu> menus = new ArrayList<>();

	        try (Connection connection = DBconnection.getConnection();
	             PreparedStatement ps = connection.prepareStatement(GET_MENUS_BY_RESTAURANT )) {

	            ps.setInt(1, restaurantId);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                Menu m = new Menu(
	                    rs.getInt("menuId"),
	                    rs.getInt("restaurantId"),
	                    rs.getString("itemName"),
	                    rs.getString("description"),
	                    rs.getDouble("price"),
	                    rs.getBoolean("isAvailable"),
	                    rs.getString("imagePath")
	                );
	                menus.add(m);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return menus;
	    }

}
