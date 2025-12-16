<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<head>
<title>Department Management</title>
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
    text-decoration: none;
}

.ellipse-btn:hover {
    background-color: #5E3A1F;
    color: white;
    text-decoration: none;
}

/* Rounded card and table */
.card {
    border-radius: 15px;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

/* Remove duplicate shadow from container */
.container {
    border-radius: 15px;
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
    background-color: #CE8DCB;
    color: black;
}

.table a[href*='delete'] {
    background-color: gray;
    color: white;
}

/* Error message styling */
.error-message {
    color: #dc3545;
    font-size: 12px;
    margin-top: 5px;
    display: none;
}

/* Input fields round corners */
.form-control {
    border-radius: 10px;
}
</style>
</head>
<body>

    <header>
        <nav class="navbar navbar-expand-md navbar-dark" style="background-color:#5E3A1F">
            <ul class="navbar-nav">
                <li><a href="adminHome.jsp" class="nav-link">Home</a></li>
            </ul>
        </nav>
    </header>
    <br>
    <div class="container col-md-5">
        <div class="card">
            <div class="card-body">
                <c:if test="${department != null}">
                    <form action="updatedep" method="post" onsubmit="return validateForm()">
                </c:if>
                <c:if test="${department == null}">
                    <form action="insertdep" method="post" onsubmit="return validateForm()">
                </c:if>

                <caption>
                    <h2>
                        <c:if test="${department != null}">
                            Edit Department
                        </c:if>
                        <c:if test="${department == null}">
                            Add New Department
                        </c:if>
                    </h2>
                </caption>

                <c:if test="${department != null}">
                    <input type="hidden" name="id" value="<c:out value='${department.id}' />" />
                </c:if>

                <fieldset class="form-group">
                    <label>Department Name</label>
                    <input type="text" value="<c:out value='${department.name}' />" class="form-control" name="name" id="name" required>
                    <div id="nameError" class="error-message">Department name can only contain letters and spaces.</div>
                </fieldset>

                <fieldset class="form-group">
                    <label>Department Location</label>
                    <input type="text" value="<c:out value='${department.location}' />" class="form-control" name="location" id="location">
                    <div id="locationError" class="error-message">Location can only contain letters, spaces, and numbers.</div>
                </fieldset>

                <fieldset class="form-group">
                    <label>Head of Department</label>
                    <input type="text" value="<c:out value='${department.dephead}' />" class="form-control" name="dephead" id="dephead">
                    <div id="depheadError" class="error-message">Head of Department can only contain letters and spaces.</div>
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

            // Department Name validation (letters and spaces only)
            const name = document.getElementById("name").value;
            const nameRegex = /^[A-Za-z\s]+$/;
            if (!nameRegex.test(name)) {
                document.getElementById("nameError").style.display = "block";
                isValid = false;
            }

            // Department Location validation (letters, spaces, numbers - optional)
            const location = document.getElementById("location").value;
            if (location) { // Only validate if location is provided
                const locationRegex = /^[A-Za-z0-9\s]+$/;
                if (!locationRegex.test(location)) {
                    document.getElementById("locationError").style.display = "block";
                    isValid = false;
                }
            }

            // Head of Department validation (letters and spaces - optional)
            const dephead = document.getElementById("dephead").value;
            if (dephead) { // Only validate if dephead is provided
                const depheadRegex = /^[A-Za-z\s]+$/;
                if (!depheadRegex.test(dephead)) {
                    document.getElementById("depheadError").style.display = "block";
                    isValid = false;
                }
            }

            return isValid;
        }
    </script>
</body>
</html>