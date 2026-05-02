<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
  <title>Edit Student</title>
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
    input[type=text], input[type=number], input[type=email] { width: 100%; padding: 10px 14px; border: 1px solid #ddd; border-radius: 6px; font-size: 15px; }
    input:focus { outline: none; border-color: #3498db; box-shadow: 0 0 0 3px rgba(52,152,219,0.15); }
    .error { color: #e74c3c; font-size: 13px; margin-top: 5px; }
    .checkbox-group { display: flex; flex-wrap: wrap; gap: 10px; margin-top: 8px; }
    .checkbox-item { display: flex; align-items: center; gap: 6px; background: #f8f9fa; padding: 6px 12px; border-radius: 6px; border: 1px solid #ddd; }
    .btn { padding: 10px 24px; border-radius: 6px; border: none; font-size: 15px; cursor: pointer; text-decoration: none; }
    .btn-success { background: #27ae60; color: white; }
    .btn-success:hover { background: #229954; }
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
  <h1>Edit Student</h1>
  <div class="card">
    <form:form action="/students/edit/${student.id}" method="post" modelAttribute="student">
      <div class="form-group">
        <label>First Name</label>
        <form:input path="firstName"/>
        <form:errors path="firstName" cssClass="error"/>
      </div>
      <div class="form-group">
        <label>Last Name</label>
        <form:input path="lastName"/>
        <form:errors path="lastName" cssClass="error"/>
      </div>
      <div class="form-group">
        <label>Email</label>
        <form:input path="email" type="email"/>
        <form:errors path="email" cssClass="error"/>
      </div>
      <div class="form-group">
        <label>Age</label>
        <form:input path="age" type="number"/>
        <form:errors path="age" cssClass="error"/>
      </div>
      <div class="form-group">
        <label>Major</label>
        <form:input path="major"/>
        <form:errors path="major" cssClass="error"/>
      </div>
      <div class="form-group">
        <label>Enrolled Courses</label>
        <div class="checkbox-group">
          <c:forEach var="course" items="${allCourses}">
            <label class="checkbox-item">
              <input type="checkbox" name="courseIds" value="${course.id}"
                      <c:forEach var="enrolled" items="${student.courses}">
                        <c:if test="${enrolled.id == course.id}">checked</c:if>
                      </c:forEach>
              />
                ${course.code} — ${course.name}
            </label>
          </c:forEach>
        </div>
      </div>
      <button type="submit" class="btn btn-success">Update Student</button>
      <a href="/students" class="btn btn-secondary">Cancel</a>
    </form:form>
  </div>
</div>
</body>
</html>