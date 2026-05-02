<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Students</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f2f5; color: #333; }
        .navbar { background: #2c3e50; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; }
        .navbar a { color: white; text-decoration: none; margin-left: 20px; font-size: 15px; }
        .navbar a:hover { color: #3498db; }
        .navbar .brand { font-size: 20px; font-weight: bold; color: #3498db; }
        .container { max-width: 1100px; margin: 40px auto; padding: 0 20px; }
        h1 { margin-bottom: 20px; color: #2c3e50; }
        h2 { margin: 40px 0 20px; color: #2c3e50; font-size: 20px; }
        .btn { padding: 9px 18px; border-radius: 6px; text-decoration: none; font-size: 14px; cursor: pointer; border: none; }
        .btn-primary { background: #3498db; color: white; }
        .btn-primary:hover { background: #2980b9; }
        .btn-warning { background: #f39c12; color: white; }
        .btn-warning:hover { background: #e67e22; }
        .alert { padding: 12px 18px; border-radius: 6px; margin-bottom: 20px; }
        .alert-success { background: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-danger  { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        table { width: 100%; border-collapse: collapse; background: white; border-radius: 10px; overflow: hidden; box-shadow: 0 2px 10px rgba(0,0,0,0.08); }
        th { background: #2c3e50; color: white; padding: 14px 16px; text-align: left; }
        td { padding: 12px 16px; border-bottom: 1px solid #eee; }
        tr:last-child td { border-bottom: none; }
        tr:hover td { background: #f8f9fa; }
        .section-divider { margin-top: 50px; border-top: 2px solid #ddd; padding-top: 30px; }
        .tag { display: inline-block; padding: 3px 8px; background: #eaf4fb; color: #2980b9; border-radius: 4px; font-size: 12px; margin: 2px; }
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
    <h1>All Students</h1>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <a href="/students/add" class="btn btn-primary" style="margin-bottom:20px; display:inline-block;">+ Add Student</a>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Email</th>
            <th>Age</th>
            <th>Major</th>
            <th>Courses</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="student" items="${students}">
            <tr>
                <td>${student.id}</td>
                <td>${student.firstName}</td>
                <td>${student.lastName}</td>
                <td>${student.email}</td>
                <td>${student.age}</td>
                <td>${student.major}</td>
                <td>
                    <c:forEach var="course" items="${student.courses}">
                        <span class="tag">${course.code}</span>
                    </c:forEach>
                </td>
                <td><a href="/students/edit/${student.id}" class="btn btn-warning">Edit</a></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <!-- INNER JOIN RESULTS SECTION -->
    <div class="section-divider">
        <h2>Students Enrolled in at Least One Course (JOIN Query Result)</h2>
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Email</th>
                <th>Major</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="student" items="${enrolledStudents}">
                <tr>
                    <td>${student.id}</td>
                    <td>${student.firstName}</td>
                    <td>${student.lastName}</td>
                    <td>${student.email}</td>
                    <td>${student.major}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>