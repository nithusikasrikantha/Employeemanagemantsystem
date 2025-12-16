<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title> </title>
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
    background-color:#5E3A1F;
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
    color:white;
}

.table a[href*='delete'] {
    background-color:#5E3A1F;
    color:white;
}
</style>
	
</head>
<body>

	<header>
		<nav class="navbar navbar-expand-md navbar-dark"
			style="background-color:#5E3A1F">
			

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
			<h3 class="text-center">List of Leave record</h3>
			<hr>
			<div class="container text-left">

				<a href="<%=request.getContextPath()%>/addleave" class="ellipse-btn">Add
					New record</a>
			</div>
			<br>
			<table class="table table-bordered">
				<thead>
					<tr>
						<th>ID</th>
						<th>Name</th>
						<th>Department</th>
						<th>Start Date</th>
						<th>End Date</th>
						<th>Reason</th>
						<th>Actions</th>
					</tr>
				</thead>
				<tbody>
					<!--   for (Todo todo: todos) {  -->
					<c:forEach var="leave" items="${listLeave}">

						<tr>
							<td><c:out value="${leave.id}" /></td>
							<td><c:out value="${leave.name}" /></td>
							<td><c:out value="${leave.department}" /></td>
							<td><c:out value="${leave.startDate}" /></td>
							<td><c:out value="${leave.endDate}" /></td>
							<td><c:out value="${leave.reason}" /></td>
							<td><a href="editleave?id=<c:out value='${leave.id}' />">Edit</a>
								&nbsp;&nbsp;&nbsp;&nbsp; <a
								href="deleteleave?id=<c:out value='${leave.id}' />">Delete</a></td>
								
								
								
						</tr>
					</c:forEach>
					<!-- } -->
				</tbody>

			</table>
		</div>
	</div>
</body>
</html>