<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Search Results</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
    <style>
        .container {
            padding: 20px;
        }
        h2 {
            color: #333;
            margin-bottom: 20px;
        }
        h4 {
            color: #555;
            margin-top: 20px;
            margin-bottom: 10px;
        }
        .table {
            border: 2px solid black; /* Black border for the entire table */
            border-collapse: collapse; /* Ensure borders don't overlap */
        }
        .table th, .table td {
            border: 1px solid black; /* Black border for each cell */
            padding: 10px; /* Add padding for better spacing */
            text-align: left;
        }
        .table th {
            background-color: black; /* Light gray background for headers */
            font-weight: bold;
            color: white;
        }
        .table td {
            color: #333;
        }
        hr {
            border: 1px solid #ccc;
            margin: 20px 0;
        }
         .menu-item {
            position: relative;
            color:black;
             
        }
        
    </style>
</head>
<body>
    <div class="container">
        <h2>Search Results</h2>
        <hr/>
 <a href="adminHome.jsp" class="menu-item">Back</a>
        <c:if test="${not empty employeeList}">
            <h4>Employees</h4>
            <table class="table table-bordered">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Department</th>
                    <th>Designation</th>
                    <th>Joining Date</th>
                </tr>
                <c:forEach var="e" items="${employeeList}">
                    <tr>
                        <td>${e.id}</td>
                        <td>${e.name}</td>
                        <td>${e.department}</td>
                        <td>${e.designation}</td>
                        <td>${e.joiningDate}</td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>

        <c:if test="${not empty adminList}">
            <h4>Admins</h4>
            <table class="table table-bordered">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Department</th>
                    <th>Designation</th>
                </tr>
                <c:forEach var="a" items="${adminList}">
                    <tr>
                        <td>${a.id}</td>
                        <td>${a.name}</td>
                        <td>${a.department}</td>
                        <td>${a.designation}</td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>

        <c:if test="${not empty departmentList}">
            <h4>Departments</h4>
            <table class="table table-bordered">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Location</th>
                    <th>Department Head</th>
                </tr>
                <c:forEach var="d" items="${departmentList}">
                    <tr>
                        <td>${d.id}</td>
                        <td>${d.name}</td>
                        <td>${d.location}</td>
                        <td>${d.dephead}</td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>

        <c:if test="${not empty projectList}">
            <h4>Projects</h4>
            <table class="table table-bordered">
                <tr>
                    <th>ID</th>
                    <th>Project Name</th>
                    <th>Project Head</th>
                    <th>Department</th>
                    <th>Duration</th>
                </tr>
                <c:forEach var="p" items="${projectList}">
                    <tr>
                        <td>${p.id}</td>
                        <td>${p.name}</td>
                        <td>${p.head}</td>
                        <td>${p.department}</td>
                        <td>${p.duration}</td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>
    </div>
</body>
</html>