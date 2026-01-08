<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.tap.DAOimplements.OrderDAOimplements"%>
<%@ page import="com.tap.model.Order"%>

<%
    // Handle cancel action
    String action = request.getParameter("action");
    Integer orderId = (Integer) session.getAttribute("lastOrderId");

    OrderDAOimplements orderDAO = new OrderDAOimplements();

    if ("cancel".equals(action) && orderId != null) {
        Order o = orderDAO.getOrderById(orderId);
        if (o != null) {
            o.setStatus("Cancelled");
            orderDAO.updateOrder(o);
        }
        session.removeAttribute("lastOrderId");
        response.sendRedirect(request.getContextPath() + "/restaurant");
        return;
    }

    if (orderId == null) {
%>
    <h2 style="text-align:center;color:red;margin-top:50px;">
        No order found. Please place an order first.
    </h2>
    <div style="text-align:center;">
        <a href="<%=request.getContextPath()%>/restaurant">Go to Restaurants</a>
    </div>
<%
        return;
    }

    Order order = orderDAO.getOrderById(orderId);
    if (order == null) {
%>
    <h2 style="text-align:center;color:red;">Order not found.</h2>
<%
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmed</title>

<style>
body {
    margin: 0;
    font-family: Arial, sans-serif;
    background: #f2f2f2;
}

.card {
    max-width: 420px;
    margin: 40px auto;
    background: white;
    border-radius: 14px;
    box-shadow: 0 8px 20px rgba(0,0,0,0.1);
    overflow: hidden;
}

.top {
    background: #2A7B9B;
background: linear-gradient(90deg, rgba(42, 123, 155, 1) 0%, rgba(62, 181, 111, 1) 62%, rgba(237, 221, 83, 1) 100%);
    color: white;
    text-align: center;
    padding: 20px;
}

.check {
    font-size: 46px;
}

.body {
    padding: 20px;
}

.row {
    display: flex;
    justify-content: space-between;
    margin: 12px 0;
}

.label {
    color: #777;
}

.value {
    font-weight: bold;
    text-align: right;
}

.total {
    margin-top: 16px;
    padding-top: 12px;
    border-top: 1px dashed #ccc;
    font-size: 18px;
}

.footer {
    padding: 20px;
    display: flex;
    gap: 10px;
}

.btn {
    flex: 1;
    text-align: center;
    padding: 12px;
    border-radius: 6px;
    text-decoration: none;
    font-size: 15px;
    color: white;
}

.order-more {
    background: #fc8019;
}

.cancel {
    background: #e53935;
}
</style>
</head>

<body>

<div class="card">

    <div class="top">
        <div class="check">✔</div>
        <h2>Order Confirmed</h2>
        <p>Your food is being prepared</p>
    </div>

    <div class="body">
        <div class="row">
            <span class="label">Order ID</span>
            <span class="value">#<%=order.getOrderId()%></span>
        </div>

        <div class="row">
            <span class="label">Delivery Address</span>
            <span class="value"><%=order.getAddress()%></span>
        </div>

        <div class="row">
            <span class="label">Payment Mode</span>
            <span class="value"><%=order.getPaymentMode()%></span>
        </div>

        <div class="row">
            <span class="label">Status</span>
            <span class="value"><%=order.getStatus()%></span>
        </div>

        <div class="row total">
            <span>Total Amount</span>
            <span>₹ <%=order.getTotalAmount()%></span>
        </div>
    </div>

    <div class="footer">
        <a href="<%=request.getContextPath()%>/restaurant" class="btn order-more">
            Order More
        </a>

        <a href="orderConfirmation.jsp?action=cancel"
           class="btn cancel"
           onclick="return confirm('Are you sure you want to cancel this order?');">
            Cancel Order
        </a>
    </div>

</div>

</body>
</html>
