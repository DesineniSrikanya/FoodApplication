<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.tap.model.Menu" %>
<%@ include file="navbar.jsp" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Menu</title>

<style>
* {
  box-sizing: border-box;
  margin: 0;
  padding: 0;
}

body {
  font-family: Arial, sans-serif;
  background: #f1f2f4;
}

/* HEADER */
.header {
  
  color: orange;
  text-align: center;
  padding: 22px;
  font-size: 60px;
  font-weight: bold;
}

/* GRID */
.menu-container {
  padding: 30px;
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 25px;
}

/* CARD */
.menu-card {
  background: white;
  border-radius: 14px;
  overflow: hidden;
  box-shadow: 0 4px 14px rgba(0,0,0,0.12);
  transition: transform 0.25s ease, box-shadow 0.25s ease;
}

.menu-card:hover {
  transform: translateY(-6px);
  box-shadow: 0 12px 30px rgba(0,0,0,0.2);
}

/* IMAGE */
.menu-card img {
  width: 100%;
  height: 180px;
  object-fit: cover;
}

/* DETAILS */
.menu-details {
  padding: 16px;
}

/* TITLE */
.menu-details h3 {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 6px;
  color: #282c3f;
}

/* DESCRIPTION */
.menu-details p {
  font-size: 14px;
  color: #686b78;
  margin-bottom: 10px;
}

/* PRICE + RATING */
.info {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.price {
  font-size: 16px;
  font-weight: bold;
  color: #282c3f;
}

.rating {
  background: #48c479;
  color: white;
  padding: 4px 8px;
  border-radius: 6px;
  font-size: 13px;
  font-weight: bold;
}

/* ETA */
.eta {
  font-size: 13px;
  color: #93959f;
  margin-bottom: 12px;
}

/* ADD BUTTON */
.add-btn {
  width: 100%;
  background: #fc8019;
  color: white;
  border: none;
  padding: 10px;
  border-radius: 8px;
  font-size: 14px;
  font-weight: bold;
  cursor: pointer;
  transition: 0.2s;
}

.add-btn:hover {
  background: #e46d0a;
}
</style>
</head>

<body>

<div class="header">Menu Items</div>

<div class="menu-container">

<%
List<Menu> allMenusByRestaurant =
    (List<Menu>) request.getAttribute("allMenusByRestaurant");

if (allMenusByRestaurant != null && !allMenusByRestaurant.isEmpty()) {
    for (Menu menu : allMenusByRestaurant) {
%>

<div class="menu-card">
  <img src="<%= menu.getImagePath() %>" alt="<%= menu.getItemName() %>">

  <div class="menu-details">
    <h3><%= menu.getItemName() %></h3>
    <p><%= menu.getDescription() %></p>

    <div class="info">
      <span class="price">&#8377; <%= menu.getPrice() %></span>
      <span class="rating">&#9733; 4.5</span>
    </div>

    <div class="eta">ETA: 30 mins</div>

    <form action="cart" method="get">
      <input type="hidden" name="itemId" value="<%= menu.getMenuId() %>">
      <input type="hidden" name="restaurantId" value="<%= menu.getRestaurantId() %>">
      <input type="hidden" name="quantity" value="1">
      <input type="hidden" name="action" value="add">
      <button type="submit" class="add-btn">ADD To Cart</button>
    </form>
  </div>
</div>

<%
    } // end for
} else {
%>
<p style="text-align:center; font-size:1.1em;">No menu items available.</p>
<%
}
%>

</div>

</body>
</html>
