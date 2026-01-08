<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.tap.model.Restaurant" %>
<%@ include file="navbar.jsp" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Restaurants</title>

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
  padding: 24px;
  font-size: 60px;
  font-weight: bold;
  box-shadow: 0 3px 10px rgba(0,0,0,0.25);
}

/* GRID */
.container {
  padding: 35px;
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 28px;
}

/* RESPONSIVE */
@media (max-width: 1200px) { .container { grid-template-columns: repeat(3, 1fr); } }
@media (max-width: 900px)  { .container { grid-template-columns: repeat(2, 1fr); } }
@media (max-width: 550px)  { .container { grid-template-columns: 1fr; } }

a {
  text-decoration: none;
  color: inherit;
}

/* CARD */
.card {
  background: white;
  border-radius: 16px;
  overflow: hidden;
  box-shadow: 0 6px 18px rgba(0,0,0,0.14);
  transition: 0.25s ease;
}

.card:hover {
  transform: translateY(-6px);
  box-shadow: 0 14px 35px rgba(0,0,0,0.25);
}

/* IMAGE */
.img-wrapper {
  position: relative;
}

.img-wrapper img {
  width: 100%;
  height: 190px;
  object-fit: cover;
}

.img-wrapper::after {
  content: "";
  position: absolute;
  inset: 0;
  background: linear-gradient(to bottom, rgba(0,0,0,0.05), rgba(0,0,0,0.5));
}

/* RATING */
.rating-badge {
  position: absolute;
  bottom: 12px;
  right: 12px;
  background: #48c479;
  color: white;
  padding: 5px 9px;
  border-radius: 6px;
  font-size: 13px;
  font-weight: bold;
}

/* BODY */
.card-body {
  padding: 18px;
}

/* TITLE */
.card-title {
  font-size: 19px;
  font-weight: bold;
  color: #282c3f;
  margin-bottom: 4px;
}

/* DESCRIPTION */
.description {
  font-size: 14px;
  color: #686b78;
  margin-bottom: 6px;
}

/* CUISINE */
.cuisine {
  font-size: 13px;
  color: #535665;
  margin-bottom: 8px;
}

/* TIME */
.card-info {
  font-size: 14px;
  color: #535665;
  margin-bottom: 6px;
}

.card-info::before {
  content: "⏰ ";
  color: #fc8019;
}

/* LOCATION */
.location {
  font-size: 13px;
  color: #93959f;
  margin-bottom: 14px;
}

.location::before {
  content: "📍 ";
}

.eta {
  color: #fc8019;
  font-weight: bold;
  margin-left: 6px;
}

/* BUTTON */
.btn {
  background: #fc8019;
  color: white;
  border: none;
  padding: 11px 0;
  width: 100%;
  border-radius: 10px;
  font-size: 14px;
  font-weight: bold;
  cursor: pointer;
}

.btn:hover {
  background: #e46d0a;
}
</style>
</head>

<body>

<div class="header">Restaurants</div>

<div class="container">

<%
List<Restaurant> allRestaurants =
    (List<Restaurant>) request.getAttribute("allRestaurants");

for (Restaurant restaurant : allRestaurants) {
%>

<a href="menu?restaurantId=<%= restaurant.getRestaurantId() %>">

  <div class="card">

    <div class="img-wrapper">
      <img src="<%= restaurant.getImagePath() %>" alt="<%= restaurant.getName() %>">
      <div class="rating-badge">★ <%= restaurant.getRating() %></div>
    </div>

    <div class="card-body">
      <div class="card-title"><%= restaurant.getName() %></div>

      <!-- SEPARATE DESCRIPTION -->
      <div class="description">
        <%= restaurant.getDescription() %>
      </div>

      <!-- CUISINE TYPE -->
      <div class="cuisine">
        <%= restaurant.getCuisineType() %>
      </div>

      <div class="card-info">
        <%= restaurant.getDeliveryTime() %> mins
      </div>

      <div class="location">
        <%= restaurant.getAddress() %>
        <span class="eta">ETA: <%= restaurant.getDeliveryTime() %> mins</span>
      </div>

      <button class="btn">View Menu</button>
    </div>

  </div>

</a>

<%
}
%>

</div>

</body>
</html>
