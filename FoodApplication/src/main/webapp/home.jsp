
<%@ page contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Foodie Express | Home</title>
  <style>
   * {
      box-sizing: border-box;
    }

    body {
      margin: 0;
      font-family: Arial, sans-serif;
      background: #f8f8f8;
      padding-top: 70px;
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
    }

    .nav-left {
      font-size: 1.6em;
      font-weight: bold;
      color: white;
    }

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
    }

    .nav-right a {
      text-decoration: none;
      color: white;
      font-weight: 500;
    }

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
    }

    .login-btn:hover {
      background: white;
      color: #ff7a00;
    }

    /* ===== HERO ===== */
    .hero {
      height: 420px;
      background-image: url("https://img.freepik.com/premium-photo/table-with-food-including-sandwich-french-fries-bowl-salad_1316263-264535.jpg?semt=ais_hybrid&w=740&q=80");
      background-size: cover;
      background-position: center;
    }

    .hero-overlay {
      height: 100%;
      background: rgba(0,0,0,0.55);
      display: flex;
      flex-direction: column;
      justify-content: center;
      align-items: center;
      color: white;
      text-align: center;
    }

    .hero-btn {
      padding: 12px 28px;
      background: #ff7a00;
      border: none;
      border-radius: 25px;
      color: white;
      cursor: pointer;
    }

    /* ===== RESTAURANTS ===== */
    .section-title {
      text-align: center;
      font-size: 2em;
      margin: 40px 0 20px;
      color: #ff7a00;
    }

    .card-grid {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
      gap: 20px;
      padding: 0 40px;
    }

    .card {
      background: white;
      border-radius: 12px;
      overflow: hidden;
      box-shadow: 0 2px 6px rgba(0,0,0,0.1);
      cursor: pointer;
      transition: transform 0.2s;
    }

    .card:hover {
      transform: scale(1.03);
    }

    .card img {
      width: 100%;
      height: 160px;
      object-fit: cover;
    }

    .card-content {
      padding: 12px;
    }

    footer {
      background: #333;
      color: white;
      text-align: center;
      padding: 20px;
      margin-top: 40px;
    }
    /* Your existing CSS here, including body { padding-top: 70px; } */
  </style>
</head>
<body>
<%@ include file="navbar.jsp" %>

<!-- ===== HERO ===== -->
<section class="hero">
  <div class="hero-overlay">
    <h1>Delicious food, delivered fresh to your doorstep</h1>
    <h3>Order from top-rated restaurants near you in just minutes</h3>
    <button class="hero-btn" onclick="location.href='restaurant'">
      Order Now
    </button>
  </div>
</section>

<h2 class="section-title">Famous Restaurants in India</h2>

<div class="card-grid">
  <!-- Restaurant 1 -->
  <a href="menu?restaurantId=9" style="text-decoration:none; color:inherit;">
    <div class="card">
      <img src="https://b.zmtcdn.com/data/reviews_photos/eb0/36bedb7f35f1739d6e21bd7247555eb0_1651221573.jpg?fit=around|960:500&crop=960:500;*,*">
      <div class="card-content">
        <h3>Subbayya Gari Hotel</h3>
        <p>⭐ 4.6 </p>
        <p>Celebrated for its traditional vegetarian Andhra thali served on banana leaves</p>
        <p>📍 Rajahmundry</p>
      </div>
    </div>
  </a>

  <!-- Restaurant 2 -->
  <a href="menu?restaurantId=10" style="text-decoration:none; color:inherit;">
    <div class="card">
      <img src="https://lh4.googleusercontent.com/proxy/Bzv8z9ILq_-ulf8zD1SdfJt1LU4URQycbzSUDaY6TKNz7lxyO0HCUZ1mzcVCoax8hKx3MWD8TzhRh4kGOl0mO_nC">
      <div class="card-content">
        <h3>Sri Kanya Comfort</h3>
        <p>⭐ 4.8 </p>
        <p>Renowned for classic Andhra meals served with bold spices and ghee</p>
        <p>📍 Hyderabad</p>
      </div>
    </div>
  </a>
  
   <!-- Restaurant 3 -->
  <a href="menu?restaurantId=11" style="text-decoration:none; color:inherit;">
    <div class="card">
      <img src="https://dynamic-media-cdn.tripadvisor.com/media/photo-o/0d/70/95/c4/tfl.jpg?w=400&h=300&s=1">
      <div class="card-content">
        <h3>Paradise Biryani</h3>
        <p>⭐ 4.8 </p>
        <p>Famous for its flavorful Andhra-style biryani and rich Mughlai dishes</p>
        <p>📍Vijayawada</p>
      </div>
    </div>
  </a>
  
  <!-- Restaurant 4 -->
  <a href="menu?restaurantId=12" style="text-decoration:none; color:inherit;">
    <div class="card">
      <img src="https://dynamic-media-cdn.tripadvisor.com/media/photo-o/11/f2/73/7e/img-20171203-112428-largejpg.jpg?w=700&h=400&s=1">
      <div class="card-content">
        <h3>Vidyarthi Bhavan</h3>
        <p>⭐ 4.8 </p>
        <p>Iconic eatery famous for its crispy, buttery masala dosa</p>
        <p>📍Banglore</p>
      </div>
    </div>
  </a>
  
  
</div>

<div class="card-grid">
<!-- Restaurant 5 -->
  <a href="menu?restaurantId=13" style="text-decoration:none; color:inherit;">
    <div class="card">
      <img src="https://dynamic-media-cdn.tripadvisor.com/media/photo-o/11/fc/54/e6/getlstd-property-photo.jpg?w=400&h=300&s=1">
      <div class="card-content">
        <h3>Meghana Foods</h3>
        <p>⭐ 4.8 </p>
        <p>Extremely popular for flavorful biryani and Andhra-inspired cuisine</p>
        <p>📍Banglore</p>
      </div>
    </div>
  </a>
  
  <!-- Restaurant 6 -->
  <a href="menu?restaurantId=14" style="text-decoration:none; color:inherit;">
    <div class="card">
      <img src="https://content3.jdmagicbox.com/v2/comp/belgaum/p5/9999px831.x831.110111115024.y2p5/catalogue/ruchira-restaurant-ganeshpur-belgaum-biryani-restaurants-5nav6eh1g2.jpg">
      <div class="card-content">
        <h3>Ruchira Restaurant</h3>
        <p>⭐ 4.8 </p>
        <p>Well known for South Indian dishes and Andhra-style meals</p>
        <p>📍Tirupati</p>
      </div>
    </div>
  </a>
  
  <!-- Restaurant 7 -->
  <a href="menu?restaurantId=15" style="text-decoration:none; color:inherit;">
    <div class="card">
      <img src="https://lh3.googleusercontent.com/UmYM13I2qTI6cy3K-MZQD-sNz9R-epZhBzjSDKOwCIhTP0sRB8L5CFrcSuPLxbrlPaRmL9qDmqexdQL57iZ43uPsCMI=w1200-rw">
      <div class="card-content">
        <h3>Bawarchi</h3>
        <p>⭐ 4.8 </p>
        <p>Iconic spot known for flavorful biryani and hearty Indian meals</p>
        <p>📍Hyderabad</p>
      </div>
    </div>
  </a>
  
  <!-- Restaurant 8 -->
  <a href="menu?restaurantId=16" style="text-decoration:none; color:inherit;">
    <div class="card">
      <img src="https://files.yappe.in/place/full/shah-ghouse-restaurant-2973992.webp">
      <div class="card-content">
        <h3>Shah Ghouse</h3>
        <p>⭐ 4.8 </p>
        <p>Renowned for Hyderabadi biryani, haleem, and kebabs</p>
        <p>📍Hyderabad</p>
      </div>
    </div>
  </a>
</div>

<footer>
  © 2025 Food Express | All Rights Reserved
</footer>

</body>
</html>
    