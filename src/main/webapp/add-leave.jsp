<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Employee Management</title>
<link rel="stylesheet"
	href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
	integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
	crossorigin="anonymous">
	<style>
/* Yellow ellipse button */
.ellipse-btn {
    background-color:gray;
    color: black;
    border: none;
    padding: 8px 25px;
    border-radius: 30px;
    font-weight: 500;
    transition: background-color 0.3s ease;
}

.ellipse-btn:hover {
    background-color: #5E3A1F;
    color: white;
    text-decoration: none;
}

/* Card round corners and shadow */
.card {
    border-radius: 20px;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
}

/* Optional: input fields round corners */
.form-control {
    border-radius: 10px;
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
	<div class="container col-md-5">
		<div class="card">
			<div class="card-body">
				<c:if test="${leave != null}">
					<form action="updateleave" method="post">
				</c:if>
				<c:if test="${leave == null}">
					<form action="insertleave" method="post">
				</c:if>

				<caption>
					<h2>
						<c:if test="${leave != null}">
            			Edit Leave
            		</c:if>
						<c:if test="${leave == null}">
            			Add New Leave
            		</c:if>
					</h2>
				</caption>

				<c:if test="${leave != null}">
					<input type="hidden" name="id" value="<c:out value='${leave.id}' />" />
				</c:if>

				<fieldset class="form-group">
					<label> Name</label> <input type="text"
						value="<c:out value='${leave.name}' />" class="form-control"
						name="name" required="required">
				</fieldset>
				<fieldset class="form-group">
					<label>Department</label> <input type="text"
						value="<c:out value='${leave.department}' />" class="form-control"
						name="department">
				</fieldset>
				<fieldset class="form-group">
					<label>Start date</label> <input type="text"
						value="<c:out value='${leave.startDate}' />" class="form-control"
						name="startDate">
				</fieldset>
				<fieldset class="form-group">
					<label>End date</label> <input type="text"
						value="<c:out value='${leave.endDate}' />" class="form-control"
						name="endDate">
				</fieldset>

				<fieldset class="form-group">
					<label>Reason</label> <input type="text"
						value="<c:out value='${leave.reason}' />" class="form-control"
						name="reason">
				</fieldset>
				

				<button type="submit" class="ellipse-btn">Save</button>
				</form>
			</div>
		</div>
	</div>
</body>
</html>