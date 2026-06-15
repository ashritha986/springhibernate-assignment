<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Employee</title>
</head>
<body>

    <h2>Employee Form</h2>
    
    <form action="${pageContext.request.contextPath}/employee/save" method="post">
        
        <input type="hidden" name="editMode" value="${editMode}" />

        <p>
            <label>Employee ID:</label><br>
            <input type="number" name="employeeId" value="${employee.employeeId}" ${editMode ? 'readonly' : ''} required />
        </p>
        <p>
            <label>Name:</label><br>
            <input type="text" name="employeeName" value="${employee.employeeName}" required />
        </p>
        <p>
            <label>Department:</label><br>
            <input type="text" name="department" value="${employee.department}" required />
        </p>
        <p>
            <label>Salary:</label><br>
            <input type="number" name="salary" value="${employee.salary}" step="0.01" required />
        </p>
        <p>
            <label>Email:</label><br>
            <input type="email" name="email" value="${employee.email}" required />
        </p>

        <button type="submit">Save Employee</button>
    </form>

</body>
</html>