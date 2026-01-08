package com.tap.DAOimplements;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderDAO;
import com.tap.DBconnection.DBconnection;
import com.tap.model.Order;

public class OrderDAOimplements implements OrderDAO {

    private String ADD_ORDER =
        "INSERT INTO `order` (userId, restaurantId, orderDate, status, paymentMode, totalAmount, address) VALUES (?, ?, ?, ?, ?, ?, ?)";

    private String GET_ORDER =
        "SELECT * FROM `order` WHERE orderId = ?";

    private String UPDATE_ORDER =
        "UPDATE `order` SET userId=?, restaurantId=?, orderDate=?, totalAmount=?, status=?, paymentMode=?, address=? WHERE orderId=?";

    private String DELETE_ORDER =
        "DELETE FROM `order` WHERE orderId=?";

    private String GET_ALL =
        "SELECT * FROM `order`";

    // ✅ IMPORTANT (FOR ORDER HISTORY)
    private String GET_ORDERS_BY_USER =
        "SELECT * FROM `order` WHERE userId = ? ORDER BY orderDate DESC";

    // ================= ADD ORDER =================
    @Override
    public int addOrder(Order order) {
        int orderId = 0;

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(ADD_ORDER, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getRestaurantId());
            ps.setTimestamp(3, order.getOrderDate());
            ps.setString(4, order.getStatus());
            ps.setString(5, order.getPaymentMode());
            ps.setDouble(6, order.getTotalAmount());
            ps.setString(7, order.getAddress());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                orderId = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return orderId;
    }

    // ================= GET ORDER BY ID =================
    @Override
    public Order getOrder(int id) {
        return getOrderById(id);
    }

    public Order getOrderById(int orderId) {
        Order order = null;

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ORDER)) {

            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                order = new Order(
                    rs.getInt("orderId"),
                    rs.getInt("userId"),
                    rs.getInt("restaurantId"),
                    rs.getTimestamp("orderDate"),
                    rs.getDouble("totalAmount"),
                    rs.getString("status"),
                    rs.getString("paymentMode"),
                    rs.getString("address")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return order;
    }

    // ================= UPDATE =================
    @Override
    public void updateOrder(Order o) {
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_ORDER)) {

            ps.setInt(1, o.getUserId());
            ps.setInt(2, o.getRestaurantId());
            ps.setTimestamp(3, o.getOrderDate());
            ps.setDouble(4, o.getTotalAmount());
            ps.setString(5, o.getStatus());
            ps.setString(6, o.getPaymentMode());
            ps.setString(7, o.getAddress());
            ps.setInt(8, o.getOrderId());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= DELETE =================
    @Override
    public void deleteOrder(int id) {
        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_ORDER)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= GET ALL ORDERS =================
    @Override
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                orders.add(new Order(
                    rs.getInt("orderId"),
                    rs.getInt("userId"),
                    rs.getInt("restaurantId"),
                    rs.getTimestamp("orderDate"),
                    rs.getDouble("totalAmount"),
                    rs.getString("status"),
                    rs.getString("paymentMode"),
                    rs.getString("address")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    // ================= ✅ ORDER HISTORY =================
    public List<Order> getOrdersByUserId(int userId) {
        List<Order> orders = new ArrayList<>();

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps =
                 con.prepareStatement(GET_ORDERS_BY_USER)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                orders.add(new Order(
                    rs.getInt("orderId"),
                    rs.getInt("userId"),
                    rs.getInt("restaurantId"),
                    rs.getTimestamp("orderDate"),
                    rs.getDouble("totalAmount"),
                    rs.getString("status"),
                    rs.getString("paymentMode"),
                    rs.getString("address")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return orders;
    }
}
