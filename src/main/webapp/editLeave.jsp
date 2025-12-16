<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="employee.management.dao.LeaveDAO, employee.management.model.Leave" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Leave</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background: linear-gradient(to bottom, #f5f7fa, #c3cfe2); min-height: 100vh; }
        .form-container { background: white; padding: 20px; border-radius: 5px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
    </style>
</head>
<body>
    <%
        int id = Integer.parseInt(request.getParameter("id"));
        LeaveDAO leaveDAO = new LeaveDAO();
        Leave leave = leaveDAO.getLeaveById(id);
    %>
    <div class="container mt-4">
        <div class="form-container">
            <h2>Edit Leave</h2>
            <form action="UpdateLeaveServlet" method="post">
                <input type="hidden" name="id" value="<%= leave.getId() %>">
                <div class="mb-3">
                    <label for="employeeName" class="form-label">Employee*</label>
                    <input type="text" class="form-control" id="employeeName" name="employeeName" value="<%= leave.getEmployeeName() %>" readonly>
                </div>
                <div class="mb-3">
                    <label for="leaveType" class="form-label">Leave Type*</label>
                    <select class="form-select" id="leaveType" name="leaveType" required>
                        <option value="Medical" <%= leave.getLeaveType().equals("Medical") ? "selected" : "" %>>Medical</option>
                        <option value="Casual" <%= leave.getLeaveType().equals("Casual") ? "selected" : "" %>>Casual</option>
                        <option value="Annual" <%= leave.getLeaveType().equals("Annual") ? "selected" : "" %>>Annual</option>
                    </select>
                </div>
                <div class="mb-3">
                    <label for="fromDate" class="form-label">From*</label>
                    <input type="date" class="form-control" id="fromDate" name="fromDate" value="<%= leave.getFromDate() %>" required>
                </div>
                <div class="mb-3">
                    <label for="toDate" class="form-label">To*</label>
                    <input type="date" class="form-control" id="toDate" name="toDate" value="<%= leave.getToDate() %>" required>
                </div>
                <div class="mb-3">
                    <label for="reason" class="form-label">Reason</label>
                    <textarea class="form-control" id="reason" name="reason" rows="3"><%= leave.getReason() != null ? leave.getReason() : "" %></textarea>
                </div>
                <div class="mb-3">
                    <label for="status" class="form-label">Leave Status</label>
                    <select class="form-select" id="status" name="status" required>
                        <option value="PENDING" <%= leave.getStatus().equals("PENDING") ? "selected" : "" %>>Pending</option>
                        <option value="APPROVED" <%= leave.getStatus().equals("APPROVED") ? "selected" : "" %>>Approved</option>
                        <option value="CANCELLED" <%= leave.getStatus().equals("CANCELLED") ? "selected" : "" %>>Cancelled</option>
                    </select>
                </div>
                <button type="submit" class="btn btn-success">Update</button>
            </form>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>