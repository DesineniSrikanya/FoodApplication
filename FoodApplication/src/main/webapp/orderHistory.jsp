<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.Order" %>
<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
    String message = (String) request.getAttribute("message");
    String error = (String) request.getAttribute("error");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order History</title>
<style>
body {
    font-family: Arial, sans-serif;
    margin: 0;
    padding: 80px 20px;
    background: #f5f5f5;
}

h1 {
    text-align: center;
    color: #ff7a00;
}

.message {
    text-align: center;
    color: green;
    font-weight: bold;
}

.error {
    text-align: center;
    color: red;
    font-weight: bold;
}

.order-card {
    background: white;
    max-width: 500px;
    margin: 20px auto;
    border-radius: 12px;
    box-shadow: 0 8px 20px rgba(0,0,0,0.1);
    overflow: hidden;
}

.order-card .header {
    background: linear-gradient(to right, #ff7a00, #ff9800);
    color: white;
    padding: 16px;
    font-size: 18px;
    font-weight: bold;
}

.order-card .body {
    padding: 16px;
}

.order-card .row {
    display: flex;
    justify-content: space-between;
    margin: 10px 0;
}

.order-card .status {
    font-weight: bold;
}

.order-card .btn {
    display: inline-block;
    padding: 10px 16px;
    border-radius: 8px;
    color: white;
    text-decoration: none;
    margin-top: 10px;
}

.order-card .cancel {
    background: #e53935;
}

.order-card .details {
    background: #fc8019;
}
</style>
</head>
<body>

<h1>Your Order History</h1>

<% if (message != null) { %>
    <div class="message"><%= message %></div>
<% } %>

<% if (error != null) { %>
    <div class="error"><%= error %></div>
<% } %>

<% if (orders == null || orders.isEmpty()) { %>
    <p style="text-align:center;color:red;">You have no orders yet.</p>
<% } else { 
    for (Order o : orders) { %>
        <div class="order-card">
            <div class="header">
                Order #<%= o.getOrderId() %> | ₹ <%= o.getTotalAmount() %>
            </div>
            <div class="body">
                <div class="row">
                    <span>Date:</span>
                    <span><%= o.getOrderDate() %></span>
                </div>
                <div class="row">
                    <span>Status:</span>
                    <span class="status"><%= o.getStatus() %></span>
                </div>
                <div class="row">
                    <span>Payment:</span>
                    <span><%= o.getPaymentMode() %></span>
                </div>
                <div class="row">
                    <span>Address:</span>
                    <span><%= o.getAddress() %></span>
                </div>

                <% if (!"Cancelled".equals(o.getStatus())) { %>
                    <a href="orderHistory?action=cancel&orderId=<%= o.getOrderId() %>" 
                       class="btn cancel"
                       onclick="return confirm('Are you sure you want to cancel this order?');">
                       Cancel Order
                    </a>
                <% } %>
            </div>
        </div>
<%  } 
} %>

</body>
</html>
