<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>	
<html>
<head>
<title>User Management</title>
<link rel="stylesheet"
    href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
    integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
    crossorigin="anonymous">
<style>
/* Yellow ellipse button */
.ellipse-btn {
    background-color: gray;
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

/* Error message styling */
.error-message {
    color: #dc3545;
    font-size: 12px;
    margin-top: 5px;
    display: none;
}
</style>
</head>
<body>

    <header>
        <nav class="navbar navbar-expand-md navbar-dark" style="background-color:#5E3A1F">
            <div></div>
            <ul class="navbar-nav">
                <li><a href="adminHome.jsp" class="nav-link">Home</a></li>
            </ul>
        </nav>
    </header>
    <br>
    <div class="container col-md-5">
        <div class="card">
            <div class="card-body">
                <c:if test="${user != null}">
                    <form action="updateuser" method="post" onsubmit="return validateForm()">
                </c:if>
                <c:if test="${user == null}">
                    <form action="insertuser" method="post" onsubmit="return validateForm()">
                </c:if>

                <caption>
                    <h2>
                        <c:if test="${user != null}">
                            Edit User
                        </c:if>
                        <c:if test="${user == null}">
                            Add New User
                        </c:if>
                    </h2>
                </caption>

                <c:if test="${user != null}">
                    <input type="hidden" name="id" value="<c:out value='${user.id}' />" />
                </c:if>

                <fieldset class="form-group">
                    <label>User Name</label>
                    <input type="text" value="<c:out value='${user.name}' />" class="form-control" name="name" id="name" required>
                    <div id="nameError" class="error-message">Name can only contain letters and spaces.</div>
                </fieldset>

                <fieldset class="form-group">
                    <label>User Email</label>
                    <input type="text" value="<c:out value='${user.email}' />" class="form-control" name="email" id="email" required>
                    <div id="emailError" class="error-message">Please enter a valid email address.</div>
                </fieldset>

                <fieldset class="form-group">
                    <label>User Phone</label>
                    <input type="text" value="<c:out value='${user.phone}' />" class="form-control" name="phone" id="phone" required>
                    <div id="phoneError" class="error-message">Phone must be a 10-digit number.</div>
                </fieldset>

                <fieldset class="form-group">
                    <label>User Salary</label>
                    <input type="text" value="<c:out value='${user.salary}' />" class="form-control" name="salary" id="salary" required>
                    <div id="salaryError" class="error-message">Salary must be a positive number.</div>
                </fieldset>

                <fieldset class="form-group">
                    <label>User Department</label>
                    <input type="text" value="<c:out value='${user.department}' />" class="form-control" name="department" id="department" required>
                    <div id="departmentError" class="error-message">Department can only contain letters and spaces.</div>
                </fieldset>

                <fieldset class="form-group">
                    <label>User Designation</label>
                    <input type="text" value="<c:out value='${user.designation}' />" class="form-control" name="designation" id="designation" required>
                    <div id="designationError" class="error-message">Designation can only contain letters and spaces.</div>
                </fieldset>

                <fieldset class="form-group">
                    <label>User Joined Date</label>
                    <input type="date" value="<c:out value='${user.joiningDate}' />" class="form-control" name="joiningDate" id="joiningDate" required>
                    <div id="joiningDateError" class="error-message">Joining date must be on or before today (2025-05-14).</div>
                </fieldset>

                <button type="submit" class="ellipse-btn">Save</button>
                </form>
            </div>
        </div>
    </div>

    <script>
        function validateForm() {
            let isValid = true;

            // Reset error messages
            document.querySelectorAll(".error-message").forEach(error => {
                error.style.display = "none";
            });

            // Name validation (letters and spaces only)
            const name = document.getElementById("name").value;
            const nameRegex = /^[A-Za-z\s]+$/;
            if (!nameRegex.test(name)) {
                document.getElementById("nameError").style.display = "block";
                isValid = false;
            }

            // Email validation
            const email = document.getElementById("email").value;
            const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
            if (!emailRegex.test(email)) {
                document.getElementById("emailError").style.display = "block";
                isValid = false;
            }

            // Phone validation (10 digits)
            const phone = document.getElementById("phone").value;
            const phoneRegex = /^\d{10}$/;
            if (!phoneRegex.test(phone)) {
                document.getElementById("phoneError").style.display = "block";
                isValid = false;
            }

            // Salary validation (positive number)
            const salary = document.getElementById("salary").value;
            if (isNaN(salary) || salary <= 0) {
                document.getElementById("salaryError").style.display = "block";
                isValid = false;
            }

            // Department validation (letters and spaces only)
            const department = document.getElementById("department").value;
            const deptRegex = /^[A-Za-z\s]+$/;
            if (!deptRegex.test(department)) {
                document.getElementById("departmentError").style.display = "block";
                isValid = false;
            }

            // Designation validation (letters and spaces only)
            const designation = document.getElementById("designation").value;
            const designationRegex = /^[A-Za-z\s]+$/;
            if (!designationRegex.test(designation)) {
                document.getElementById("designationError").style.display = "block";
                isValid = false;
            }

            // Joining Date validation (not in the future)
            const joiningDate = document.getElementById("joiningDate").value;
            const today = new Date("2025-05-14"); // Today's date as per system
            const inputDate = new Date(joiningDate);
            if (isNaN(inputDate) || inputDate > today) {
                document.getElementById("joiningDateError").style.display = "block";
                isValid = false;
            }

            return isValid;
        }
    </script>
</body>
</html>