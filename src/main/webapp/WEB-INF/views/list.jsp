<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee List</title>

<style>
table {
border-collapse: collapse;
width: 80%;
}

th, td {
border: 1px solid black;
padding: 8px;
text-align: center;
}

button {
padding: 5px 12px;
cursor: pointer;
}
</style>

</head>

<body>

<h2>Employee List</h2>

<a href="${pageContext.request.contextPath}/addEmployee.jsp">
<button type="button">Add New Employee</button>
</a> 
<a href="${pageContext.request.contextPath}/user/admindashboard.jsp">
    <button type="button">Back to dashboard</button>
</a>

<table>

<tr>
<th>ID</th>
<th>Name</th>
<th>DOB</th>
<th>Position</th>
<th>Department</th>
<th>Action</th>
</tr>

<c:forEach var="emp" items="${employees}">

<tr>

<td>${emp.id}</td>
<td>${emp.name}</td>
<td>${emp.dob}</td>
<td>${emp.position}</td>
<td>${emp.department}</td>

<td>
<a href="${pageContext.request.contextPath}/employees/update?id=${emp.id}">
    <button type="button">Edit</button>
</a>


    <!-- REPLACE THE OLD DeleteServlet FORM WITH THIS -->
    <form action="${pageContext.request.contextPath}/employees/delete" method="post" style="display: inline;">
        <input type="hidden" name="id" value="${emp.id}">
        <button type="submit" onclick="return confirm('Are you sure you want to delete this employee?')">
            Delete
        </button>
    </form>
</td>

</tr>

</c:forEach>

<c:if test="${empty employees}">
<tr>
<td colspan="6">No employees found.</td>
</tr>
</c:if>

</table>

<br>

<a href="addEmployee.jsp">car</a>

</body>
</html>
