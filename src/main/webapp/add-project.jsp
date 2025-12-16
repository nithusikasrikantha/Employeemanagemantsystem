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
				<c:if test="${project != null}">
					<form action="updatepro" method="post">
				</c:if>
				<c:if test="${project == null}">
					<form action="insertpro" method="post">
				</c:if>

				<caption>
					<h2>
						<c:if test="${project != null}">
            			Edit Leave
            		</c:if>
						<c:if test="${project == null}">
            			Add New Project
            		</c:if>
					</h2>
				</caption>

				<c:if test="${project != null}">
					<input type="hidden" name="id" value="<c:out value='${project.id}' />" />
				</c:if>

				<fieldset class="form-group">
					<label> Project Name</label> <input type="text"
						value="<c:out value='${project.name}' />" class="form-control"
						name="name" required="required">
				</fieldset>
				<fieldset class="form-group">
					<label>Project head</label> <input type="text"
						value="<c:out value='${project.head}' />" class="form-control"
						name="head">
				</fieldset>
				<fieldset class="form-group">
					<label>Department</label> <input type="text"
						value="<c:out value='${project.department}' />" class="form-control"
						name="department">
				</fieldset>
				<fieldset class="form-group">
					<label>Duration</label> <input type="text"
						value="<c:out value='${project.duration}' />" class="form-control"
						name="reason">
				</fieldset>
				

				<button type="submit" class="ellipse-btn">Save</button>
				</form>
			</div>
		</div>
	</div>
</body>
</html>