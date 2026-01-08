<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.tap.model.User" %>

<%
    User user = (User) session.getAttribute("user");
%>

<style>
  * { box-sizing: border-box; }
  body {
    margin: 0;
    padding-top: 70px; /* leave space for fixed navbar */
    font-family: Arial, sans-serif;
  }

  /* ===== NAVBAR ===== */
  .navbar {
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 70px;
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 0 30px;
    background: linear-gradient(to right, #ff7a00, #ff9800);
    z-index: 2000;
    box-shadow: 0 4px 12px rgba(0,0,0,0.15);
  }

  .nav-left { font-size: 1.6em; font-weight: bold; color: white; cursor: pointer; }
  .nav-center input {
    width: 320px;
    padding: 8px 16px;
    border-radius: 20px;
    border: none;
    outline: none;
  }

  .nav-right {
    list-style: none;
    display: flex;
    gap: 16px;
    align-items: center;
    margin: 0;
    padding: 0;
    position: relative;
  }

  .nav-right li a { text-decoration: none; color: white; font-weight: 500; padding: 6px 10px; }
  .cart-btn {
    background: white;
    color: #ff7a00 !important;
    padding: 6px 14px;
    border-radius: 20px;
    font-weight: bold;
  }

  .login-btn {
    border: 2px solid white;
    padding: 6px 14px;
    border-radius: 20px;
    transition: all 0.3s ease;
  }
  .login-btn:hover { background: white; color: #ff7a00; }

  /* ===== PROFILE DROPDOWN ===== */
  .profile-wrapper { position: relative; }
  .profile-btn {
    display: flex;
    align-items: center;
    gap: 6px;
    cursor: pointer;
    font-weight: bold;
    color: white;
    padding: 6px 10px;
    border-radius: 20px;
    border: 2px solid white;
    transition: all 0.3s ease;
  }
  .profile-btn:hover { background: white; color: #ff7a00; }

  .profile-dropdown {
    display: none;
    position: absolute;
    top: 48px;
    right: 0;
    width: 220px;
    background: #3F5EFB;
background: #2282a8;
background: linear-gradient(90deg, rgba(34, 130, 168, 1) 0%, rgba(57, 184, 154, 1) 30%, rgba(87, 199, 133, 1) 50%, rgba(237, 221, 83, 1) 100%);
    border-radius: 12px;
    box-shadow: 0 8px 20px rgba(0,0,0,0.2);
    overflow: hidden;
    z-index: 1000;
    flex-direction: column;
  }

  .profile-wrapper:hover .profile-dropdown { display: flex; }

  .profile-dropdown .user-info {
    padding: 12px;
    text-align: center;
    border-bottom: 1px solid rgba(255,255,255,0.3);
  }

  .profile-dropdown .user-info .avatar {
    background: white;
    color: #ff7a00;
    font-weight: bold;
    border-radius: 50%;
    width: 48px;
    height: 48px;
    display: inline-flex;
    align-items: center;
    justify-content: center;
    font-size: 20px;
    margin-bottom: 6px;
  }

  .profile-dropdown .user-info strong { display: block; color: white; font-size: 16px; }
  .profile-dropdown .user-info span { display: block; font-size: 12px; color: #fff9f0; }

  .profile-dropdown a {
    display: block;
    text-align: center;
    padding: 12px;
    font-weight: bold;
    color: white !important;
    text-decoration: none;
    transition: all 0.3s ease;
  }

  .profile-dropdown a:hover {
    background: rgba(255,255,255,0.2);
    color: white !important;
  }
  .order{
  background:purple;
  }

  .logout-btn {
    background: linear-gradient(90deg, #ff3c00, #ff9800);
  }
  .logout-btn:hover { background: linear-gradient(90deg, #ff9800, #ff3c00); }
</style>

<!-- ===== NAVBAR HTML ===== -->
<nav class="navbar">
  <div class="nav-left" onclick="location.href='<%=request.getContextPath()%>/home.jsp'">
    🍴 Food Express
  </div>

  <div class="nav-center">
    <input type="text" placeholder="Search restaurants or food..." />
  </div>

  <ul class="nav-right">
    <li><a href="<%=request.getContextPath()%>/home.jsp">Home</a></li>
    <li><a href="<%=request.getContextPath()%>/restaurant">Restaurants</a></li>
    <li><a href="<%=request.getContextPath()%>/cart.jsp" class="cart-btn">🛒 Cart</a></li>

    <% if (user != null) { %>
        <!-- ✅ Logged-in user -->
        <li class="profile-wrapper">
            <div class="profile-btn">
                👤 <%= user.getUsername() %> ▼
            </div>
            <div class="profile-dropdown">
                <div class="user-info">
                    <div class="avatar"><%= user.getUsername().substring(0,1).toUpperCase() %></div>
                    <strong><%= user.getUsername() %></strong>
                    <span><%= user.getEmail() %></span>
                </div>
                <!-- Order History link -->
               <a href="orderHistory">Order History</a>
               
                <!-- Logout -->
                <a href="<%=request.getContextPath()%>/logout" class="logout-btn">Logout</a>
            </div>
        </li>
    <% } else { %>
        <!-- ❌ Not logged in -->
        <li><a href="<%=request.getContextPath()%>/login.jsp" class="login-btn">Login</a></li>
        <li><a href="<%=request.getContextPath()%>/register.jsp" class="login-btn">Sign Up</a></li>
    <% } %>
  </ul>
</nav>
