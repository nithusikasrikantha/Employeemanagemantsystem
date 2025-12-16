<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Employee Management </title>
<link rel="stylesheet"
	href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
	integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
	crossorigin="anonymous">
	<style>
/* Yellow ellipse button */
.ellipse-btn {
    background-color:gray;
    color: white;
    border: none;
    padding: 8px 25px;
    border-radius: 30px;
    font-weight: 500;
    transition: background-color 0.3s ease;
    text-decoration: none;
}

.ellipse-btn:hover {
    background-color: #5E3A1F;
    color: white;
    text-decoration: none;
}

/* Rounded card and table */
.container, .table {
    border-radius: 15px;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

/* Optional: Style action links */
.table a {
    padding: 4px 12px;
    border-radius: 20px;
    text-decoration: none;
    font-size: 0.9rem;
    font-weight: 500;
}

.table a[href*='edit'] {
    background-color:gray;
    color: white;
}

.table a[href*='delete'] {
    background-color:#5E3A1F;
    color: white;
}
</style>
	
</head>
<body>

	<header>
		<nav class="navbar navbar-expand-md navbar-dark"
			style="background-color: #5E3A1F">
			<div>
				
			</div>

			<ul class="navbar-nav">
				<li><a href="adminHome.jsp"
					class="nav-link">Home</a></li>
			</ul>
		</nav>
	</header>
	<br>

	<div class="row">
		<!-- <div class="alert alert-success" *ngIf='message'>{{message}}</div> -->

		<div class="container">
			<h3 class="text-center">List of Employees</h3>
			<hr>
			<div class="container text-left">

				<a href="<%=request.getContextPath()%>/newemployee" class="ellipse-btn">Add
					New Employee</a>
			</div>
			<br>
			<table class="table table-bordered">
				<thead>
					<tr>
						<th>ID</th>
						<th>Name</th>
						<th>Email</th>
						<th>Phone</th>
						<th>Salary</th>
						<th>Department</th>
						<th>Designation</th>
						<th>Actions</th>
					</tr>
				</thead>
				<tbody>
					<!--   for (Todo todo: todos) {  -->
					<c:forEach var="employee" items="${listEmployee}">

						<tr>
							<td><c:out value="${employee.id}" /></td>
							<td><c:out value="${employee.name}" /></td>
							<td><c:out value="${employee.email}" /></td>
							<td><c:out value="${employee.phone}" /></td>
							<td><c:out value="${employee.salary}" /></td>
							<td><c:out value="${employee.department}" /></td>
							<td><c:out value="${employee.designation}" /></td>
							<td><a href="editemployee?id=<c:out value='${employee.id}' />">Edit</a>
								&nbsp;&nbsp;&nbsp;&nbsp; <a
								href="deleteemployee?id=<c:out value='${employee.id}' />">Delete</a></td>
								
								
								
						</tr>
					</c:forEach>
					<!-- } -->
				</tbody>

			</table>
		</div>
	</div>
</body>
</html>