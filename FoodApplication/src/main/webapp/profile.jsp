<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.tap.model.User" %>

<%
    User user = (User) session.getAttribute("user");
    if(user == null){
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>
<style>
body { margin:0; font-family:Arial,sans-serif; background:#f4f4f4; }
.container { max-width:420px; margin:90px auto; background:white; border-radius:14px; box-shadow:0 8px 20px rgba(0,0,0,0.1); overflow:hidden;}
.header { background: linear-gradient(to right,#ff7a00,#ff9800); color:white; text-align:center; padding:24px;}
.header h2 { margin:0;}
.avatar { font-size:50px; margin-bottom:10px;}
.body { padding:20px;}
.row { display:flex; justify-content:space-between; margin:14px 0; border-bottom:1px solid #eee; padding-bottom:8px;}
.label { color:#777;}
.value { font-weight:bold;}
.footer { display:flex; gap:10px; padding:20px;}
.btn { flex:1; text-align:center; padding:12px; border-radius:8px; text-decoration:none; color:white; font-weight:bold;}
.home { background:#fc8019; }
.logout { background:#e53935; }
</style>
</head>
<body>

<div class="container">

  <div class="header">
    <div class="avatar">👤</div>
    <h2><%= user.getUsername() %></h2>
    <p><%= user.getEmail() %></p>
  </div>

  <div class="body">
    <div class="row">
      <span class="label">Name</span>
      <span class="value"><%= user.getUsername() %></span>
    </div>

    <div class="row">
      <span class="label">Email</span>
      <span class="value"><%= user.getEmail() %></span>
    </div>
  </div>

  <div class="footer">
    <a href="<%=request.getContextPath()%>/home.jsp" class="btn home">Home</a>
    <a href="<%=request.getContextPath()%>/logout" class="btn logout">Logout</a>
  </div>

</div>

</body>
</html>
