<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Home Page</title>
    <style>
       body {
    font-family: Arial, sans-serif;
    margin: 0;
    padding: 0;
    background: url('/img/emp.jpg') no-repeat center center fixed #f4f4f4; /* Added fallback color */
    background-size: cover;
}

        .navbar {
            background-color: white;
            color: black;
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 15px 50px;
        }

        .navbar .logo {
            font-size: 24px;
            font-weight: bold;
            color: black;
        }

        .navbar nav {
            display: flex;
            align-items: center;
        }

        .navbar nav a {
            color: black;
            text-decoration: none;
            margin: 0 15px;
            font-size: 16px;
            position: relative;
            cursor: pointer;
            padding: 10px;
        }

       
        .dropdown {
            display: none;
            position: absolute;
            background-color: white;
            color: black;
            box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
            border-radius: 5px;
            padding: 10px;
            top: 40px;
            left: 0;
            width: 120px;
        }

        .dropdown a {
            display: block;
            padding: 8px;
            text-decoration: none;
            color: black;
        }

        .dropdown a:hover {
            background-color: #ddd;
        }

        .menu-item {
            position: relative;
            color:black;
             
        }

        .widgets {
            display: flex;
            justify-content: left;
            gap: 40px;
            margin-top: 20px;
            margin-left: 30px;
        }

        .clock, .calendar {
            background-color: white;
            padding: 10px;
            border-radius: 30px;
            color: black;
            font-size: 14px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.2);
            min-width: 80px;
            text-align: center;
        }

       
        .bottom-section {
            padding: 40px;
            background-color: rgba(255, 255, 255, 0.9);
            margin: 400px auto 0;
            border-radius: 20px;
            box-shadow: 0 6px 15px rgba(0,0,0,0.1);
           
        }

        .bottom-cards {
            display: flex;
            gap: 30px;
            flex-wrap: wrap;
            justify-content: center;
            margin-top: 20px;
            
        }

        .card {
            background-color: white;
            padding: 25px;
            width: 300px;
            border-radius: 15px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }

        .card h3 {
            margin-top: 0;
        }

        .card ul {
            padding-left: 20px;
        }

        .card p {
            font-size: 14px;
            color: #444;
        }
      
        
       
    </style>
</head>
<body>

<div class="navbar">
    <div class="logo" id="animatedLogo"></div>
   
    <nav>
    <div>
    
  
    </div>
    
<form action="MultiSearchServlet" method="get" style="text-align:center; margin: 20px;">
  <input type="text" name="keyword" placeholder="type" 
    style="padding: 6px 15px; width: 200px; border: 2px solid #5E3A1F; border-radius: 25px; outline: none; font-size: 14px;">
  <button type="submit"
    style="padding: 6px 20px; background-color: black; color: white; border: none; border-radius: 25px; font-size: 14px; font-weight: bold;">
    Search
  </button>
</form>

</form>
   <div class="menu-item" >
            <a onclick="toggleDropdown('homeDropdown')">Employee</a>
            <div class="dropdown" id="homeDropdown">
                <a href="add-employee.jsp">Add</a>
                <a href="<%=request.getContextPath()%>/list">View</a>
            </div>
        </div>

        <div class="menu-item">
            <a onclick="toggleDropdown('aboutDropdown')">Admin</a>
            <div class="dropdown" id="aboutDropdown">
                <a href="add-admin.jsp">Add</a>
                <a href="<%=request.getContextPath()%>/adminlist">View</a>
            </div>
        </div>

        <div class="menu-item">
            <a onclick="toggleDropdown('servicesDropdown')">Department</a>
            <div class="dropdown" id="servicesDropdown">
                <a href="add-department.jsp">Add</a>
                <a href="<%=request.getContextPath()%>/deplist">View</a>
            </div>
        </div>

        <div class="menu-item">
            <a onclick="toggleDropdown('blogDropdown')">Leave</a>
            <div class="dropdown" id="blogDropdown">
                <a href="manageLeave.jsp">Manage</a>
                
                
                
            </div>
        </div>

        <a href="index.jsp" class="menu-item">Logout<span>&rarr;</span></a>
    </nav>
</div>

<div class="widgets">
    <div class="clock" id="clock"></div>
    <div class="calendar" id="calendar"></div>
</div>



<!-- Bottom Section Content -->
<div class="bottom-section">
    <h2 style="color: #5E3A1F;"> Welcome, Admin!</h2>
    <p style="font-size: 16px; color: black;">
        You are logged in as a system administrator. Here, you can manage employees, departments, leave applications, and maintain overall system performance.
    </p>

    <div class="bottom-cards">
        <div class="card">
            <h3 style="color: #5E3A1F;">Upcoming Tasks</h3>
            <ul>
                <li>Review Leave Request - EMP101</li>
                <li>Verify new Admin details</li>
                <li>Update IT Department data</li>
                <li>Backup system database</li>
            </ul>
        </div>

        <div class="card">
            <h3 style="color: #5E3A1F;"> System Notice</h3>
            <p>Maintenance is scheduled for <strong>Friday, 9:00 PM - 11:00 PM</strong>. Please ensure all data is saved before this time.</p>
        </div>

        <div class="card">
            <h3 style="color: #5E3A1F">IT Support</h3>
            <p><strong>Email:</strong> support@ankrtech.com<br><strong>Phone:</strong> +94 77 123 4567</p>
        </div>
    </div>
</div>

<script>
    function updateClock() {
        const now = new Date();
        document.getElementById("clock").textContent = now.toLocaleTimeString();
    }
    setInterval(updateClock, 1000);
    updateClock();

    function updateCalendar() {
        const now = new Date();
        const options = { weekday: 'long', year: 'numeric', month: 'long', day: 'numeric' };
        document.getElementById("calendar").textContent = now.toLocaleDateString(undefined, options);
    }
    updateCalendar();

    function animateText(elementId, text, speed) {
        let element = document.getElementById(elementId);
        let index = 0;
        function typeLetter() {
            if (index < text.length) {
                element.innerHTML += text[index++];
                setTimeout(typeLetter, speed);
            } else {
                setTimeout(() => {
                    element.innerHTML = "";
                    index = 0;
                    typeLetter();
                }, 2000);
            }
        }
        typeLetter();
    }

    document.addEventListener("DOMContentLoaded", function () {
        animateText("animatedLogo", "ANKR Technologies", 200);
    });

    function toggleDropdown(id) {
        document.querySelectorAll(".dropdown").forEach(d => {
            if (d.id !== id) d.style.display = "none";
        });
        let dropdown = document.getElementById(id);
        dropdown.style.display = dropdown.style.display === "block" ? "none" : "block";
    }

    document.addEventListener("click", function (e) {
        if (!e.target.closest(".menu-item")) {
            document.querySelectorAll(".dropdown").forEach(d => d.style.display = "none");
        }
    });
</script>

</body>
<footer style="background-color: black; color: #fff; padding: 40px 60px; font-family: Arial, sans-serif;">
  <div style="display: flex; justify-content: space-between; flex-wrap: wrap;">
    
    <!-- Left Side: Contact Info -->
    <div style="flex: 1; min-width: 250px; margin-bottom: 20px;">
      <p style="margin-bottom: 20px;">
        <img src="https://img.icons8.com/ios-filled/20/ffffff/marker.png" style="vertical-align: middle; margin-right: 10px;" />
        <strong>21 Wimukthi mawatha</strong><br> &nbsp&nbsp&nbspMalabe, Sri Lanka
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


</html>

