
<%@ page contentType="text/html; charset=UTF-8" %>
    

<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    
    <style>
    * {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: "Segoe UI", Arial, sans-serif;
}

body {
    min-height: 100vh;
    background: linear-gradient(to right, #ffe29f, #ffc94b);
    display: flex;
    align-items: center;
    justify-content: center;
}

.container {
    background: #ffffff;
    width: 380px;
    padding: 30px 25px;
    border-radius: 10px;
    box-shadow: 0 15px 35px rgba(0,0,0,0.2);
}

.container h2 {
    text-align: center;
    margin-bottom: 20px;
    color: #333;
}

.form-group {
    margin-bottom: 15px;
}

.form-group label {
    display: block;
    font-size: 14px;
    margin-bottom: 6px;
    color: #555;
}

.form-group input {
    width: 100%;
    padding: 11px;
    border-radius: 6px;
    border: 1px solid #ccc;
    font-size: 14px;
}

.form-group input:focus {
    outline: none;
    border-color: #667eea;
}

button {
    width: 100%;
    padding: 12px;
    background: orange;
    border: none;
    color: white;
    font-size: 15px;
    border-radius: 6px;
    cursor: pointer;
    font-weight: bold;
}

button:hover {
    background: orange;
}

.footer-text {
    margin-top: 15px;
    text-align: center;
    font-size: 13px;
    color: #666;
}
    
    </style>
    
</head>
<body>
<%@ include file="navbar.jsp" %>
<div class="container">
    <h2>Sign in</h2>
    <form action="loginUser" method="post">
        <div class="form-group">
            <label>Email</label>
            <input type="email" name="email" placeholder="Enter email" required>
        </div>

        <div class="form-group">
            <label>Password</label>
            <input type="password" name="password" placeholder="Enter password" required>
        </div>

        <button style=background-color: orange;type="submit">Login</button>
    </form>

    <div class="footer-text">
        Forgot password? Contact admin
    </div>
</div>

</body>
</html>
    