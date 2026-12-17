<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>
</head>
<body>

    <c:if test="${not empty errorMessage}">
        <div style="color: red;">
            ${errorMessage}
        </div>
    </c:if>

    <form action="" method="POST">
        Name: <input type="text" name="name" required> <br><br>
        
        Date of Birth: 
        <input type="date" name="dob" max="<%= java.time.LocalDate.now().minusYears(18) %>" required> <br><br>
        
        Position: <input type="text" name="position" required> <br><br>
        
        Department: 
        <select name="departmentId" required>
            <option value="">--Select Department--</option>
            <c:forEach var="dept" items="${departments}">
                <option value="${dept.id}">${dept.name}</option>
            </c:forEach>
        </select> <br><br>
        
        <input type="submit" value="Add">
    </form>

</body>
</html>
