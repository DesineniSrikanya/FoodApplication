package com.tap.DAOimplements;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderItemDAO;
import com.tap.DBconnection.DBconnection;
import com.tap.model.OrderItem;

public class OrderItemDAOimplements implements OrderItemDAO{
	
	
	private String ADD_ORDERITEM =
	        "INSERT INTO orderitem (orderId, menuId, quantity, totalAmount) VALUES (?, ?, ?, ?)";

	    private String GET_ORDERITEM =
	        "SELECT * FROM orderitem WHERE orderItemId = ?";

	    // Fixed SQL to include 'quantity'
	    private String UPDATE_ORDERITEM =
	        "UPDATE orderitem SET orderId=?, menuId=?, quantity=?, totalAmount=? WHERE orderItemId=?";

	    private String DELETE_ORDERITEM =
	        "DELETE FROM orderitem WHERE orderItemId=?";

	    private String GET_ALL =
	        "SELECT * FROM orderitem";

	    @Override
	    public void addOrderItem(OrderItem o) {
	        Connection connection = DBconnection.getConnection();
	        try {
	            PreparedStatement ps = connection.prepareStatement(ADD_ORDERITEM);
	            ps.setInt(1, o.getOrderId());
	            ps.setInt(2, o.getMenuId());
	            ps.setInt(3, o.getQuantity());       // ✅ Fixed
	            ps.setDouble(4, o.getTotalAmount());  // ✅ Fixed
	            ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public OrderItem getOrderItem(int id) {
	        Connection connection = DBconnection.getConnection();
	        OrderItem o = null;
	        try {
	            PreparedStatement ps = connection.prepareStatement(GET_ORDERITEM);
	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                int orderItemId = rs.getInt("orderItemId");
	                int orderId = rs.getInt("orderId");
	                int menuId = rs.getInt("menuId");
	                int quantity = rs.getInt("quantity"); // ✅ Fixed
	                double totalAmount = rs.getDouble("totalAmount");
	                o = new OrderItem(orderItemId, orderId, menuId, totalAmount, quantity);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return o;
	    }

	    @Override
	    public void updateOrderItem(OrderItem o) {
	        Connection connection = DBconnection.getConnection();
	        try {
	            PreparedStatement ps = connection.prepareStatement(UPDATE_ORDERITEM);
	            ps.setInt(1, o.getOrderId());
	            ps.setInt(2, o.getMenuId());
	            ps.setInt(3, o.getQuantity());        // ✅ Fixed
	            ps.setDouble(4, o.getTotalAmount());   // ✅ Fixed
	            ps.setInt(5, o.getOrderItemId());
	            ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void deleteOrderItem(int id) {
	        Connection connection = DBconnection.getConnection();
	        try {
	            PreparedStatement ps = connection.prepareStatement(DELETE_ORDERITEM);
	            ps.setInt(1, id);
	            ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public List<OrderItem> getAllOrderItems() {
	        List<OrderItem> items = new ArrayList<>();
	        Connection connection = DBconnection.getConnection();
	        try {
	            PreparedStatement ps = connection.prepareStatement(GET_ALL);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                int orderItemId = rs.getInt("orderItemId");
	                int orderId = rs.getInt("orderId");
	                int menuId = rs.getInt("menuId");
	                int quantity = rs.getInt("quantity");      // ✅ Fixed
	                double totalAmount = rs.getDouble("totalAmount");
	                OrderItem o = new OrderItem(orderItemId, orderId, menuId, totalAmount, quantity);
	                items.add(o);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return items;
	    }

	    public List<OrderItem> getItemsByOrderId(int orderId) {
	        List<OrderItem> list = new ArrayList<>();
	        try {
	            Connection con = DBconnection.getConnection();
	            String sql = "SELECT * FROM orderitem WHERE orderId=?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setInt(1, orderId);
	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                OrderItem oi = new OrderItem();
	                oi.setOrderItemId(rs.getInt("orderItemId"));
	                oi.setOrderId(rs.getInt("orderId"));
	                oi.setMenuId(rs.getInt("menuId"));
	                oi.setQuantity(rs.getInt("quantity"));           // ✅ Fixed
	                oi.setTotalAmount(rs.getDouble("totalAmount"));
	                list.add(oi);
	            }
	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }

}
