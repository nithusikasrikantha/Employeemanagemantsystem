<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register</title>
    <script src="https://kit.fontawesome.com/a076d05399.js" crossorigin="anonymous"></script>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            background-image: url('background.jpg');
            background-size: cover;
            padding-left: 50px;
        }

        .container {
            text-align: center;
        }

        .login-box {
            background: white;
            padding: 40px;
            width: 400px;
            border-radius: 12px;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.3);
            display: inline-block;
        }

        h2 {
            margin-bottom: 25px;
            font-size: 26px;
            color: #333;
        }

        .input-group {
            text-align: left;
            margin-bottom: 20px;
        }

        .input-group label {
            display: block;
            font-size: 16px;
            margin-bottom: 6px;
        }

        .input-box {
            display: flex;
            align-items: center;
            border: 1px solid #ccc;
            padding: 12px;
            border-radius: 6px;
        }

        .input-box i {
            margin-right: 12px;
            color: #777;
            font-size: 18px;
        }

        .input-box input, .input-box select {
            border: none;
            outline: none;
            width: 100%;
            font-size: 16px;
            padding: 5px;
        }

        .login-btn {
            width: 100%;
            padding: 14px;
            background: #5E3A1F;
            color: white;
            font-size: 18px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            margin-top: 12px;
            font-weight: bold;
        }

        .login-btn:hover {
            background: gray;
        }

        .links {
            display: flex;
            justify-content: space-between;
            margin-top: 15px;
            font-size: 15px;
        }

        .links a {
            text-decoration: none;
            color: #007bff;
        }

        .links a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="login-box">
            <h2>Register</h2>
            <form action="RegisterServlet" method="post">
                <% if (request.getAttribute("errorMessage") != null) { %>
                    <p style="color:red;"><%= request.getAttribute("errorMessage") %></p>
                <% } %>
                <div class="input-group">
                    <label>Your email</label>
                    <div class="input-box">
                        <i class="fas fa-user"></i>
                        <input type="email" name="email" placeholder="Enter your email" required>
                    </div>
                </div>
                <div class="input-group">
                    <label>Your password</label>
                    <div class="input-box">
                        <i class="fas fa-lock"></i>
                        <input type="password" name="password" placeholder="Enter your password" required>
                    </div>
                </div>
                <div class="input-group">
                    <label>Your role</label>
                    <div class="input-box">
                        <i class="fas fa-briefcase"></i>
                        <select name="role" required>
                            <option value="admin">Admin</option>
                            <option value="employee">Employee</option>
                        </select>
                    </div>
                </div>
                <button type="submit" class="login-btn">Register</button>
                <div class="links">
                    <a href="index.jsp">Back to Login</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html>