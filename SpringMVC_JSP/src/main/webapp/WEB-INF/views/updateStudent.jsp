<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Update Student</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <h2 class="text-center mb-4">Update Student</h2>

    <div class="card shadow p-4">
        <%--@elvariable id="student" type="com.example.SpringMVC_JSP.model.Student"--%>
        <form:form action="/student/updateStudent/id" method="post" modelAttribute="student">

<%--            cái này là tui muốn tự nhấn id , ông có thể dùng cách gắn id từ thằng student.id vào --%>

            <div class="mb-3">
                <label for="email" class="form-label">Id:</label>
                <input type="number" class="form-control" placeholder="Enter your id" name="id">
            </div>

            <div class="mb-3">
                <label for="email" class="form-label">Email:</label>
                <form:input path="email" type="email" id="email" class="form-control" placeholder="Enter your email" required="true"/>
            </div>

            <div class="mb-3">
                <label for="firstName" class="form-label">First Name:</label>
                <form:input path="first_name" type="text" id="firstName" class="form-control" placeholder="Enter your first name" required="true"/>
            </div>

            <div class="mb-3">
                <label for="lastName" class="form-label">Last Name:</label>
                <form:input path="last_name" type="text" id="lastName" class="form-control" placeholder="Enter your last name" required="true"/>
            </div>

            <button type="submit" class="btn btn-success w-100">Submit</button>
        </form:form>

        <div class="text-center mt-3">
            <a href="/student/getlistStudents" class="btn btn-secondary">Back to List</a>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>