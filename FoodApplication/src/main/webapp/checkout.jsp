<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout | Foodie Express</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: linear-gradient(to right, #ffe29f, #ffc94b);
    display: flex;
    justify-content: center;
    align-items: center;
    min-height: 100vh;
    margin: 0;
}

.container {
    width: 400px;
    background: white;
    padding: 20px;
    border-radius: 10px;
    box-shadow: 0 10px 25px rgba(0,0,0,0.2);
}

h2 {
    text-align: center;
    font-size: 24px;
    margin-bottom: 20px;
}

label {
    display: block;
    margin-top: 15px;
    font-weight: bold;
}

input, textarea, select {
    width: 100%;
    padding: 8px;
    margin-top: 5px;
    border-radius: 5px;
    border: 1px solid #ccc;
}

input[type="submit"] {
    margin-top: 20px;
    width: 100%;
    padding: 10px;
    background-color: #ff7a00;
    color: white;
    border: none;
    cursor: pointer;
    font-size: 16px;
    border-radius: 8px;
}

input[type="submit"]:hover {
    background-color: #e86a00;
}
</style>
</head>

<body>

<div class="container">
    <h2>Checkout</h2>

    <form action="<%= request.getContextPath() %>/checkout" method="post">

        <label>Full Name:</label>
        <input type="text" name="name" required>

        <label>Mobile Number:</label>
        <input type="text" name="mobile" required>

        <label>Email:</label>
        <input type="email" name="email" required>

        <label>Delivery Address:</label>
        <textarea name="address" required></textarea>

        <label>Payment Method:</label>
        <select name="paymentMethod" required>
            <option value="Credit Card">Credit Card</option>
            <option value="Debit Card">Debit Card</option>
            <option value="Cash on Delivery">Cash on Delivery</option>
        </select>

        <input type="submit" value="Place Order">

    </form>
</div>

</body>
</html>
