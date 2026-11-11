<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Management System</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
            background-color: #f4f6f8;
        }

        h1, h2 {
            color: #243447;
        }

        .form-box, .list-box {
            background-color: white;
            padding: 20px;
            margin-bottom: 24px;
            border: 1px solid #d5dbe1;
            border-radius: 8px;
        }

        label {
            display: inline-block;
            width: 110px;
            margin: 8px 0;
        }

        input {
            padding: 8px;
            width: 240px;
        }

        button, .button {
            padding: 8px 12px;
            border: 0;
            border-radius: 4px;
            background-color: #1769aa;
            color: white;
            text-decoration: none;
            cursor: pointer;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            padding: 10px;
            border: 1px solid #d5dbe1;
            text-align: left;
        }

        th {
            background-color: #e9eef3;
        }

        .delete-button {
            background-color: #b42318;
        }
    </style>
</head>
<body>
    <h1>Employee Management System</h1>

    <div class="form-box">
        <h2>Add or Update Employee</h2>
        <form action="${pageContext.request.contextPath}/employees/save" method="post">
            <input type="hidden" name="id" value="${employee.id}">

            <div>
                <label for="name">Name:</label>
                <input id="name" type="text" name="name" value="${employee.name}" required>
            </div>
            <div>
                <label for="email">Email:</label>
                <input id="email" type="email" name="email" value="${employee.email}" required>
            </div>
            <div>
                <label for="department">Department:</label>
                <input id="department" type="text" name="department" value="${employee.department}" required>
            </div>
            <div>
                <label for="salary">Salary:</label>
                <input id="salary" type="number" name="salary" min="0" step="0.01" value="${employee.salary}" required>
            </div>

            <button type="submit">Save Employee</button>
            <a class="button" href="${pageContext.request.contextPath}/employees">Clear Form</a>
        </form>
    </div>

    <div class="list-box">
        <h2>Employees</h2>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Department</th>
                    <th>Salary</th>
                    <th>10% Bonus</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${employees}" var="currentEmployee">
                    <tr>
                        <td><c:out value="${currentEmployee.id}"/></td>
                        <td><c:out value="${currentEmployee.name}"/></td>
                        <td><c:out value="${currentEmployee.email}"/></td>
                        <td><c:out value="${currentEmployee.department}"/></td>
                        <td><c:out value="${currentEmployee.salary}"/></td>
                        <td><c:out value="${currentEmployee.calculateBonus()}"/></td>
                        <td>
                            <a class="button" href="${pageContext.request.contextPath}/employees/edit/${currentEmployee.id}">Edit</a>
                            <form action="${pageContext.request.contextPath}/employees/delete/${currentEmployee.id}" method="post" style="display: inline;">
                                <button class="delete-button" type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty employees}">
                    <tr>
                        <td colspan="7">No employees yet. Add the first employee using the form above.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>
