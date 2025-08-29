<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit Student Page</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">

    </head>
    <body>
        <div class="container mt-5">
            <h1 class="text-center mb-4">Edit Student</h1>

            <form action="students" method="get">
                <input type="hidden" name="action" value="updateStudent">
                <input type="hidden" name="id" value="${student.id}">

                <div class="mb-3">
                    <label for="name" class="form-label">Name:</label>
                    <input type="text" class="form-control" id="name" name="name" 
                           value="${student.name}" required>
                </div>

                <div class="mb-3">
                    <label for="subject" class="form-label">Subject:</label>
                    <input type="text" class="form-control" id="subject" name="subject" 
                           value="${student.subject}" required>
                </div>

                <div class="mb-3">
                    <label for="dept" class="form-label">Department:</label>
                    <input type="text" class="form-control" id="dept" name="dept" 
                           value="${student.dept}" required>
                </div>

                <div class="d-grid gap-2 d-md-flex justify-content-md-end">
                    <button type="submit" class="btn btn-primary me-md-2">Update Student</button>
                    <a href="students?action=list" class="btn btn-secondary">Cancel</a>
                </div>
            </form>
        </div>
    </body>
</html>
