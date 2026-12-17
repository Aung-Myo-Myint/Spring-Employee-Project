<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Employee</title>
</head>

<body>

<h2>Edit Employee</h2>

<c:if test="${not empty errorMessage}">
<p style="color:red">${errorMessage}</p>
</c:if>

<form action="${pageContext.request.contextPath}/employees/edit" method="post">

<input type="hidden" name="id" value="${employees.id}">

Name:
<input type="text" name="name"
value="${employees.name}" required>
<br>

DOB:
<input type="date" name="dob"
value="${employees.dob}"
max="<%= java.time.LocalDate.now().minusYears(18) %>"
required>
<br>

Position:
<input type="text" name="position"
value="${employees.position}" required>
<br>

Department:
<select name="departmentId" required>
    <c:forEach var="dept" items="${departments}">
        <option value="${dept.id}" ${dept.id == employees.departmentId ? 'selected' : ''}>
            ${dept.name}
        </option>
    </c:forEach>
</select>
<br>

<button type="submit">Update Employee</button>

</form>

<a href="${pageContext.request.contextPath}/employees/list">
Back to Employee List
</a>

</body>
</html>
