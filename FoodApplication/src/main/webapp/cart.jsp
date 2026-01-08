<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.Map, com.tap.model.Cart, com.tap.model.CartItem" %>
<%@ include file="navbar.jsp" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Cart | Foodie Express</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0" />

<style>
body {
    margin: 0;
    font-family: Arial, sans-serif;
    background: linear-gradient(to right, #ffe29f, #ffc94b);
    display: flex;
    justify-content: center;
    align-items: center;
    min-height: 100vh;
}

.cart-box {
    background: #fffaf0;
    width: 600px;
    border-radius: 15px;
    padding: 25px;
    box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
}

.cart-title {
    text-align: center;
    font-size: 1.8em;
    font-weight: bold;
    margin-bottom: 20px;
}

.cart-item {
    background: white;
    border-radius: 12px;
    padding: 15px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
    margin-bottom: 15px;
}

.item-info h3 { margin: 0 0 5px; }
.item-info p { margin: 3px 0; font-size: 0.9em; }

.subtotal { color: #ff5722; font-weight: bold; }

.controls {
    display: flex;
    align-items: center;
    gap: 10px;
}

.qty-btn {
    background: #ff9800;
    color: white;
    border: none;
    width: 30px;
    height: 30px;
    border-radius: 8px;
    font-size: 18px;
    cursor: pointer;
}

.remove-btn {
    background: #ff4d4d;
    color: white;
    border: none;
    padding: 6px 12px;
    border-radius: 8px;
    cursor: pointer;
}

.total {
    text-align: right;
    font-size: 1.2em;
    font-weight: bold;
    margin: 15px 0;
}

.cart-actions {
    display: flex;
    justify-content: space-between;
    margin-top: 20px;
}

.add-btn, .checkout-btn {
    background: #ff7a00;
    color: white;
    border: none;
    padding: 10px 18px;
    border-radius: 10px;
    cursor: pointer;
}

.checkout-btn:disabled {
    background: #cccccc;
    cursor: not-allowed;
}
</style>
</head>

<body>
<%
    Cart cart = (Cart) session.getAttribute("cart");
    Map<Integer, CartItem> items = (cart != null) ? cart.getItems() : null;
    Integer oldRestaurantId = (Integer) session.getAttribute("oldRestaurantId");
    boolean cartEmpty = (items == null || items.isEmpty());
%>

<div class="cart-box">
    <div class="cart-title">Your Cart</div>

    <div id="cartItems">
    <%
        if (!cartEmpty) {
            for (CartItem item : items.values()) {
    %>
        <div class="cart-item">
            <div class="item-info">
                <h3><%= item.getName() %></h3>
                <p>Price: ₹<%= item.getPrice() %></p>
                <p class="subtotal">Subtotal: ₹<%= item.getPrice() * item.getQuantity() %></p>
            </div>

            <div class="controls">
                <form action="cart" method="get">
                    <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                    <input type="hidden" name="restaurantId" value="<%= oldRestaurantId %>">
                    <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
                    <input type="hidden" name="action" value="update">
                    <button type="submit" class="qty-btn">−</button>
                </form>

                <span><%= item.getQuantity() %></span>

                <form action="cart" method="get">
                    <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                    <input type="hidden" name="restaurantId" value="<%= oldRestaurantId %>">
                    <input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
                    <input type="hidden" name="action" value="update">
                    <button type="submit" class="qty-btn">+</button>
                </form>

                <form action="cart" method="get">
                    <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                    <input type="hidden" name="restaurantId" value="<%= oldRestaurantId %>">
                    <input type="hidden" name="action" value="remove">
                    <button type="submit" class="remove-btn">Remove</button>
                </form>
            </div>
        </div>
    <%
            }
        } else {
    %>
        <div style="text-align:center; padding:30px 0;">
            <div style="font-size:80px;">🧺</div>
            <p style="font-size:1.2em;">Your cart is empty.</p>
        </div>
    <%
        }
    %>
    </div>

    <div class="total">
        Total Price: ₹<%= (cart != null) ? cart.getTotalPrice() : 0 %>
    </div>

    <div class="cart-actions">
        <% if (cartEmpty) { %>
    <button class="add-btn"
        onclick="location.href='restaurant'">
        Add Items
    </button>
<% } else { %>
    <button class="add-btn"
        onclick="location.href='menu?restaurantId=<%= oldRestaurantId %>'">
        Add More Items
    </button>
<% } %>
        
        
        

        <!-- ✅ Small change: go via GET to checkout.jsp -->
        <button class="checkout-btn"
            <%= cartEmpty ? "disabled" : "" %>
            onclick="location.href='<%= request.getContextPath() %>/checkout.jsp'">
            Proceed to Checkout
        </button>
    </div>
</div>

</body>
</html>
