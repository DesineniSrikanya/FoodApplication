package com.tap.DAOimplements;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.DBconnection.DBconnection;
import com.tap.model.Restaurant;

public class RestaurantDAOimplements implements RestaurantDAO{
	
	private static final String ADD_RESTAURANT =
            "INSERT INTO restaurant (name, cuisineType, deliveryTime, address, adminUserId, rating, isActive, imagePath) " +
            "VALUES (?,?,?,?,?,?,?,?)";

    private static final String GET_RESTAURANT =
            "SELECT * FROM restaurant WHERE restaurantId=?";

    private static final String UPDATE_RESTAURANT =
            "UPDATE restaurant SET name=?, cuisineType=?, deliveryTime=?, address=?, adminUserId=?, rating=?, isActive=?, imagePath=? " +
            "WHERE restaurantId=?";

    private static final String DELETE_RESTAURANT =
            "DELETE FROM restaurant WHERE restaurantId=?";

    private static final String GET_ALL_RESTAURANTS =
            "SELECT * FROM restaurant";
    
    //ADD_RESTAURANt//
    
    @Override
    public void addRestaurant(Restaurant r) {

        Connection connection = DBconnection.getConnection();

        try {
            PreparedStatement ps = connection.prepareStatement(ADD_RESTAURANT);
            ps.setString(1, r.getName());
            ps.setString(2, r.getCuisineType());
            ps.setString(3, r.getDeliveryTime());
            ps.setString(4, r.getAddress());
            ps.setInt(5, r.getAdminUserId());
            ps.setDouble(6, r.getRating());
            ps.setBoolean(7, r.isActive());
            ps.setString(8, r.getImagePath());
            ps.setString(9, r.getDescription());

            ps.executeUpdate();
            System.out.println(" Restaurant Added");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    //GET_RESTAURANT//
    
    @Override
    public Restaurant getRestaurant(int id) {

        Connection connection = DBconnection.getConnection();
        Restaurant r = null;

        try {
            PreparedStatement ps = connection.prepareStatement(GET_RESTAURANT);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                r = new Restaurant();
                r.setRestaurantId(rs.getInt("restaurantId"));
                r.setName(rs.getString("name"));
                r.setCuisineType(rs.getString("cuisineType"));
                r.setDeliveryTime(rs.getString("deliveryTime"));
                r.setAddress(rs.getString("address"));
                r.setAdminUserId(rs.getInt("adminUserId"));
                r.setRating(rs.getDouble("rating"));
                r.setActive(rs.getBoolean("isActive"));
                r.setImagePath(rs.getString("imagePath"));
                r.setDescription(rs.getString("Description"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return r;
    }
    
    //UPDATE_RESTAURANT//
    
    @Override
    public void updateRestaurant(Restaurant r) {

        Connection connection = DBconnection.getConnection();

        try {
            PreparedStatement ps = connection.prepareStatement(UPDATE_RESTAURANT);
            ps.setString(1, r.getName());
            ps.setString(2, r.getCuisineType());
            ps.setString(3, r.getDeliveryTime());
            ps.setString(4, r.getAddress());
            ps.setInt(5, r.getAdminUserId());
            ps.setDouble(6, r.getRating());
            ps.setBoolean(7, r.isActive());
            ps.setString(8, r.getImagePath());
            ps.setInt(9, r.getRestaurantId());
            ps.setString(10, r.getDescription());
           

            ps.executeUpdate();
            System.out.println(" Restaurant Updated");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    //DELETE_RESTAURAnt
    
    @Override
    public void deleteRestaurant(int id) {

        Connection connection = DBconnection.getConnection();

        try {
            PreparedStatement ps = connection.prepareStatement(DELETE_RESTAURANT);
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println(" Restaurant Deleted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    //Get_all
    
    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> list = new ArrayList<>();
        Connection connection = DBconnection.getConnection();

        try {
            PreparedStatement ps = connection.prepareStatement(GET_ALL_RESTAURANTS);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Restaurant r = new Restaurant();
                r.setRestaurantId(rs.getInt("restaurantId"));
                r.setName(rs.getString("name"));
                r.setCuisineType(rs.getString("cuisineType"));
                r.setDeliveryTime(rs.getString("deliveryTime"));
                r.setAddress(rs.getString("address"));
                r.setAdminUserId(rs.getInt("adminUserId"));
                r.setRating(rs.getDouble("rating"));
                r.setActive(rs.getBoolean("isActive"));
                r.setImagePath(rs.getString("imagePath"));
                r.setDescription(rs.getString("Description"));
               

                list.add(r);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


}
