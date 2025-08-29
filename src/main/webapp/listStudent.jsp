<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
    <head>
        <title>Student List</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container mt-5">
            <h1 class="text-center mb-4">Student List</h1>

            <div class="text-end mb-3">
                <a href="students?action=new" class="btn btn-success">Add New Student</a>
            </div>

            <table class="table table-striped table-bordered">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Subject</th>
                        <th>Department</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="student" items="${students}">
                        <tr>
                            <td>${student.id}</td>
                            <td>${student.name}</td>
                            <td>${student.subject}</td>
                            <td>${student.dept}</td>
                            <td>
                                <a href="students?action=edit&id=${student.id}" class="btn btn-warning btn-sm">Edit</a>
                                <a href="students?action=deleteStudent&id=${student.id}" 
                                   class="btn btn-danger btn-sm" 
                                   onclick="return confirm('Are you sure you want to delete this student?')">Delete</a>
                            </td>

                        </tr>
                    </c:forEach>
                </tbody>
            </table>

            <a href="index.jsp" class="btn btn-secondary">Back to Home</a>
        </div>
    </body>
</html>

<!--
<form action="students" method="post" style="display:inline;">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="id" value="${student.id}">
                                    <button type="submit" class="btn btn-danger btn-sm" 
                                            onclick="return confirm('Are you sure you want to delete this student?')">
                                        Delete
                                    </button>
                                </form>
-->