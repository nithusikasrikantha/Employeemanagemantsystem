<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="javax.servlet.http.HttpSession" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Apply for Leave</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
         body {
            margin: 0;
            font-family: Arial, sans-serif;
            background-color: #fff;
            display: flex;
            justify-content: center; /* Center horizontally */
            align-items: center; /* Center vertically */
            min-height: 100vh;
        }
        /* Remove unused sidebar styles */
        .sidebar {
            display: none; /* Since sidebar is removed in HTML */
        }
        .profile, .nav-menu, .nav-item, .sub-menu, .sub-item, .footer {
            display: none; /* Remove unused styles */
        }
        .content {
            margin-left: 0; /* Remove margin since sidebar is gone */
            flex-grow: 1;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            background-color: #fff;
        }
        .form-container {
            background: #fff;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
            max-width: 400px;
            width: 100%;
        }
        .form-container h2 {
            font-size: 24px;
            font-weight: bold;
            margin-bottom: 20px;
            color: #333;
            text-align: center; /* Ensure title is centered */
        }
        .form-label {
            font-weight: bold;
            color: #333;
            margin-bottom: 5px;
        }
        .form-select,
        .form-control {
            border: 1px solid #ccc;
            border-radius: 5px;
            padding: 10px;
            font-size: 14px;
            margin-bottom: 15px;
            width: 100%; /* Ensure full width */
            box-sizing: border-box;
        }
        .form-control[rows="3"] {
            resize: none;
        }
        .btn-success {
            background-color: black;
            border: none;
            padding: 10px 20px;
            border-radius: 5px;
            font-size: 16px;
            width: 100%;
            color: #fff;
        }
        .btn-success:hover {
            background-color: #5a6268;
        }
        .error-message {
            color: #dc3545;
            font-size: 14px;
            margin-top: 5px;
            display: none;
        }
         .menu-item {
            position: relative;
            color:black;
             
        }
        
    </style>
</head>
<body>


    <div class="form-container">
    <a href="employeeDashboard.jsp" class="menu-item">Back</a>
        <h2 class="text-center">Apply for Leave</h2>
        <form action="ApplyLeaveServlet" method="post" id="leaveForm" onsubmit="return validateForm()">
            <div class="mb-3">
                <label for="leaveType" class="form-label">Leave Type</label>
                <select class="form-select" id="leaveType" name="leaveType" required>
                    <option value="">Select</option>
                    <option value="Medical">Medical</option>
                    <option value="Casual">Casual</option>
                    <option value="Annual">Annual</option>
                </select>
            </div>
            <div class="mb-3">
                <label for="fromDate" class="form-label">From</label>
                <input type="date" class="form-control" id="fromDate" name="fromDate" required>
                <div id="fromDateError" class="error-message">From date cannot be before today.</div>
            </div>
            <div class="mb-3">
                <label for="toDate" class="form-label">To</label>
                <input type="date" class="form-control" id="toDate" name="toDate" required>
                <div id="toDateError" class="error-message">To date cannot be before From date.</div>
            </div>
            <div class="mb-3">
                <label for="reason" class="form-label">Reason</label>
                <textarea class="form-control" id="reason" name="reason" rows="3"></textarea>
            </div>
            <div class="text-center">
                <button type="submit" class="btn btn-success">Apply</button>
            </div>
        </form>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Set minimum date for From and To fields to today
        document.addEventListener("DOMContentLoaded", function () {
            const today = new Date();
            // Format date to yyyy-MM-dd for input type="date"
            const todayString = today.toISOString().split("T")[0];

            const fromDateInput = document.getElementById("fromDate");
            const toDateInput = document.getElementById("toDate");

            // Set the minimum date for From date to today
            fromDateInput.setAttribute("min", todayString);

            // Dynamically update the To date's minimum based on From date
            fromDateInput.addEventListener("change", function () {
                toDateInput.setAttribute("min", fromDateInput.value);
            });
        });

        // Form validation on submit
        function validateForm() {
            const fromDateInput = document.getElementById("fromDate");
            const toDateInput = document.getElementById("toDate");
            const fromDateError = document.getElementById("fromDateError");
            const toDateError = document.getElementById("toDateError");

            const today = new Date();
            today.setHours(0, 0, 0, 0); // Reset time to start of day for comparison
            const fromDate = new Date(fromDateInput.value);
            const toDate = new Date(toDateInput.value);

            let isValid = true;

            // Reset error messages
            fromDateError.style.display = "none";
            toDateError.style.display = "none";

            // Check if From date is before today
            if (fromDate < today) {
                fromDateError.style.display = "block";
                isValid = false;
            }

            // Check if To date is before From date
            if (toDate < fromDate) {
                toDateError.style.display = "block";
                isValid = false;
            }

            return isValid;
        }
    </script>
</body>
</html>