<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="javax.servlet.http.HttpSession" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employee</title>
    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            display: flex;
            flex-direction: column; /* Ensure footer stays at the bottom */
            min-height: 100vh;
            background-image: url('background.jpg');
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;
        }
        .header {
            width: 100%;
            background-color: black;
            color: white;
            position: fixed;
            top: 0;
            left: 0;
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 10px 20px;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
            z-index: 1000;
            border-bottom-left-radius: 10px;
            border-bottom-right-radius: 10px;
        }
        .logo {
            font-size: 20px;
            font-weight: bold;
        }
        .nav-menu {
            display: flex;
            align-items: center;
            gap: 20px;
        }
        .nav-item {
            display: inline-block;
            padding: 8px 15px;
            color: white;
            text-decoration: none;
            font-size: 14px;
            transition: color 0.3s;
        }
        .nav-item:hover {
            color: #555;
        }
        .login-btn {
            background-color: #000;
            color: #fff;
            padding: 8px 15px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            text-decoration: none;
            font-size: 14px;
        }
        .login-btn:hover {
            background-color: #333;
        }
        .icons {
            display: flex;
            align-items: center;
            gap: 15px;
        }
        .search-icon, .menu-icon {
            font-size: 18px;
            cursor: pointer;
        }
        .search-icon:hover, .menu-icon:hover {
            color: #555;
        }
        .main-content {
            margin-top: 60px; /* Adjust to avoid overlap with header */
            padding: 20px;
            width: 100%;
            flex: 1; /* Ensure main content takes up available space */
        }
        footer {
            background-color: black;
            color: #fff;
            padding: 40px 60px;
            font-family: Arial, sans-serif;
            width: 100%;
        }
    </style>
</head>
<body>
    <div class="header">
        <div class="logo">ANKR Technologies</div>
        <div class="nav-menu">
            <a href="profile.jsp" class="nav-item">Profile</a>
            <a href="applyLeave.jsp" class="nav-item">Apply leave</a>
            <a href="viewLeave.jsp" class="nav-item">Leave status</a>
            <a href="#" class="nav-item">About us</a>
        </div>
        <div class="icons">
            <a href="index.jsp" class="login-btn">Logout <span>→</span></a>
        </div>
    </div>
    <div class="main-content">
        <!-- Add your main content here -->
    </div>
    <footer style="background-color: black; color: #fff; padding: 40px 60px; font-family: Arial, sans-serif;">
        <div style="display: flex; justify-content: space-between; flex-wrap: wrap;">
            <!-- Left Side: Contact Info -->
            <div style="flex: 1; min-width: 250px; margin-bottom: 20px;">
                <p style="margin-bottom: 20px;">
                    <img src="https://img.icons8.com/ios-filled/20/ffffff/marker.png" style="vertical-align: middle; margin-right: 10px;" />
                    <strong>21 Wimukthi mawatha</strong><br> &nbsp;&nbsp;&nbsp;Malabe, Sri Lanka
                </p>
                <p style="margin-bottom: 20px;">
                    <img src="https://img.icons8.com/ios-filled/20/ffffff/phone.png" style="vertical-align: middle; margin-right: 10px;" />
                    <strong>+94 779876465</strong>
                </p>
                <p>
                    <img src="https://img.icons8.com/ios-filled/20/ffffff/email.png" style="vertical-align: middle; margin-right: 10px;" />
                    <a href="mailto:support@company.com" style="color: #fff; text-decoration: none;"><strong>ankrtech@gmail.com</strong></a>
                </p>
            </div>

            <!-- Right Side: About + Social Icons -->
            <div style="flex: 1; min-width: 250px;">
                <h3 style="color: #fff; margin-bottom: 15px;">About Us</h3>
                <p style="color: #ccc; line-height: 1.5; margin-bottom: 20px;">
                    We are a passionate team committed to delivering high-quality digital solutions. Our goal is to make technology simple and accessible for everyone.
                </p>
                <!-- Social Icons -->
                <div>
                    <a href="#" style="margin-right: 10px;">
                        <img src="https://img.icons8.com/ios-filled/24/ffffff/facebook-new.png" />
                    </a>
                    <a href="#" style="margin-right: 10px;">
                        <img src="https://img.icons8.com/ios-filled/24/ffffff/twitter.png" />
                    </a>
                    <a href="#" style="margin-right: 10px;">
                        <img src="https://img.icons8.com/ios-filled/24/ffffff/linkedin.png" />
                    </a>
                    <a href="#">
                        <img src="https://img.icons8.com/ios-filled/24/ffffff/github.png" />
                    </a>
                </div>
            </div>
        </div>
    </footer>
    <script>
        function toggleSubMenu(id) {
            var subMenu = document.getElementById(id);
            if (subMenu.style.display === "block") {
                subMenu.style.display = "none";
            } else {
                subMenu.style.display = "block";
            }
        }
    </script>
</body>
</html>