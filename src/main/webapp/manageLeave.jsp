<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="employee.management.dao.LeaveDAO, employee.management.model.Leave, java.util.List, javax.servlet.http.HttpSession" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Leave</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
       body {
            margin: 0;
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            display: flex;
            justify-content: center; /* Center horizontally */
            align-items: flex-start; /* Align to the top */
            min-height: 100vh;
        }
        .content {
            margin-left: 0;
            padding: 20px;
            flex-grow: 1;
            display: flex;
            justify-content: center;
            align-items: flex-start; /* Align to the top */
            min-height: 100vh;
        }
        .table-container {
            background: #fff;
            padding: 40px; /* Increased padding for larger appearance */
            border-radius: 15px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.1);
            max-width: 1000px; /* Increased max-width for a larger table */
            width: 100%;
            margin-top: 50px; /* Added margin to move it down slightly */
        }
        .table-container h2 {
            font-size: 24px;
            font-weight: bold;
            margin-bottom: 20px;
            color: #333;
            text-align: center;
        }
        .table {
            width: 100%;
            border-collapse: collapse;
            font-size: 14px;
        }
        .table th, .table td {
            padding: 12px 15px;
            text-align: left;
            border-bottom: 1px solid #e5e7eb;
        }
        .table th {
            background-color: black;
            color: #fff;
            font-weight: 600;
            text-transform: uppercase;
        }
        .table td {
            color: #333;
        }
        .btn-edit {
            background-color: #4b5563;
            color: #fff;
            border: none;
            padding: 5px 10px;
            border-radius: 5px;
            text-decoration: none;
            transition: background-color 0.3s;
        }
        .btn-edit:hover {
            background-color: #374151;
        }
        .btn-delete {
            background-color: #8B4513;
            color: #fff;
            border: none;
            padding: 5px 10px;
            border-radius: 5px;
            text-decoration: none;
            transition: background-color 0.3s;
        }
        .btn-delete:hover {
            background-color: #6d3510;
        }
        .badge {
            padding: 5px 10px;
            border-radius: 15px;
            font-size: 12px;
        }
        .badge.bg-warning {
            background-color: red !important;
            color: white;
        }
        .badge.bg-success {
            background-color: #28a745 !important;
            color: #fff;
        }
        .badge.bg-danger {
            background-color: #dc3545 !important;
            color: #fff;
        }
        .btn-add-new {
            background-color: #6b7280;
            color: #fff;
            border: none;
            padding: 8px 15px;
            border-radius: 5px;
            text-decoration: none;
            margin-bottom: 20px;
            display: inline-block;
            transition: background-color 0.3s;
        }
        .btn-add-new:hover {
            background-color: #5a6268;
        }
         .menu-item {
            position: relative;
            color:black;
             
        }
        
    </style>
</head>
<body>
    
    <div class="content">
        <div class="table-container">
         <a href="adminHome.jsp" class="menu-item">Back</a>
            <h2 class="text-center mb-4">Manage Leave</h2>
           
            <table class="table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Employee Name</th>
                        <th>Leave Type</th>
                        <th>Duration</th>
                        <th>Leave Status</th>
                        <th>Reason</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        String role = (String) session.getAttribute("role");
                        LeaveDAO leaveDAO = new LeaveDAO();
                        List<Leave> leaves = leaveDAO.getAllLeaves();
                        int count = 1;
                        for (Leave leave : leaves) {
                    %>
                    <tr>
                        <td><%= count++ %></td>
                        <td><%= leave.getEmployeeName() %></td>
                        <td><%= leave.getLeaveType() %></td>
                        <td><%= leave.getFromDate() %> To <%= leave.getToDate() %></td>
                        <td>
                            <span class="badge <%= leave.getStatus().equals("APPROVED") ? "bg-success" : leave.getStatus().equals("CANCELED") ? "bg-danger" : "bg-warning" %>">
                                <%= leave.getStatus() %>
                            </span>
                        </td>
                        <td><%= leave.getReason() != null ? leave.getReason() : "" %></td>
                        <td>
                            <% if ("admin".equals(role)) { %>
                                <a href="editLeave.jsp?id=<%= leave.getId() %>" class="btn-edit">Edit</a>
                                <a href="DeleteLeaveServlet?id=<%= leave.getId() %>" class="btn-delete">Delete</a>
                            <% } %>
                        </td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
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