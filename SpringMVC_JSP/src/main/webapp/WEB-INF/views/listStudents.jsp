<%@ page import="com.example.SpringMVC_JSP.model.Student" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <h1 class="text-center text-primary mb-4">Student List</h1>

    <table class="table table-striped table-bordered table-hover shadow">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Email</th>
            <th>Action</th>
            <th>Delete</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<Student> studentList = (List<Student>) request.getAttribute("studentList");
            if (studentList != null) {
                for (Student s : studentList) {
        %>
        <tr>
            <td><%= s.getId() %></td>
            <td><%= s.getFirst_name() %></td>
            <td><%= s.getLast_name() %></td>
            <td><%= s.getEmail() %></td>
            <td class="btn"><a href="/student/showUpdate?id=<%= s.getId() %>" style="text-decoration: none ; color: green">Update</a></td>
            <td class="btn"><a href="/student/delete/<%= s.getId() %>" style="text-decoration: none ; color: red">Delete</a></td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="4" class="text-center text-danger">No students found!</td>
        </tr>
        <%
            }
        %>
        </tbody>
    </table>

    <div class="text-center mt-3">
        <a href="/student/create" class="btn btn-success">Add New Student</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>