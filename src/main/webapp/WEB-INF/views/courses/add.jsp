<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Course</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f2f5; color: #333; }
        .navbar { background: #2c3e50; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; }
        .navbar a { color: white; text-decoration: none; margin-left: 20px; font-size: 15px; }
        .navbar .brand { font-size: 20px; font-weight: bold; color: #3498db; }
        .container { max-width: 600px; margin: 40px auto; padding: 0 20px; }
        h1 { margin-bottom: 30px; color: #2c3e50; }
        .card { background: white; border-radius: 10px; padding: 30px; box-shadow: 0 2px 10px rgba(0,0,0,0.08); }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 6px; font-weight: 600; font-size: 14px; }
        input[type=text], input[type=number] { width: 100%; padding: 10px 14px; border: 1px solid #ddd; border-radius: 6px; font-size: 15px; }
        input:focus { outline: none; border-color: #3498db; box-shadow: 0 0 0 3px rgba(52,152,219,0.15); }
        .error { color: #e74c3c; font-size: 13px; margin-top: 5px; }
        .btn { padding: 10px 24px; border-radius: 6px; border: none; font-size: 15px; cursor: pointer; text-decoration: none; }
        .btn-primary { background: #3498db; color: white; }
        .btn-primary:hover { background: #2980b9; }
        .btn-secondary { background: #95a5a6; color: white; margin-left: 10px; }
        .btn-secondary:hover { background: #7f8c8d; }
    </style>
</head>
<body>
<nav class="navbar">
    <span class="brand">StudentCourse App</span>
    <div>
        <a href="/students">Students</a>
        <a href="/courses">Courses</a>
    </div>
</nav>
<div class="container">
    <h1>Add New Course</h1>
    <div class="card">
        <form:form action="/courses/add" method="post" modelAttribute="course">
            <div class="form-group">
                <label>Course Name</label>
                <form:input path="name" placeholder="e.g. Introduction to Programming"/>
                <form:errors path="name" cssClass="error"/>
            </div>
            <div class="form-group">
                <label>Course Code</label>
                <form:input path="code" placeholder="e.g. CS101"/>
                <form:errors path="code" cssClass="error"/>
            </div>
            <div class="form-group">
                <label>Credits</label>
                <form:input path="credits" type="number" placeholder="e.g. 3"/>
                <form:errors path="credits" cssClass="error"/>
            </div>
            <div class="form-group">
                <label>Department</label>
                <form:input path="department" placeholder="e.g. Computer Science"/>
                <form:errors path="department" cssClass="error"/>
            </div>
            <button type="submit" class="btn btn-primary">Add Course</button>
            <a href="/courses" class="btn btn-secondary">Cancel</a>
        </form:form>
    </div>
</div>
</body>
</html>