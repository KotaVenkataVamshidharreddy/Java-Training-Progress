<!--<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Form</title>

    <style>
        .form-box {
            width: 180px;
            border: 4px solid black;
            padding: 20px;
            margin: 30px auto;
        }

        label {
            display: inline-block;
            width: 60px;
            margin-bottom: 12px;
            font-weight: bold;
        }

        input {
            width: 90px;
            border: 3px solid black;
            border-radius: 10px;
            padding: 5px;
            font-weight: bold;
        }

        button {
            margin-top: 15px;
            padding: 5px 12px;
            border: 3px solid black;
            border-radius: 8px;
            font-weight: bold;
            cursor: pointer;
        }
    </style>
</head>

<body>

    <div class="form-box">

        <form action="submit.jsp" method="post">

            <label for="no">No:</label>
            <input type="number" id="no" name="no" value="101" required>
            <br>

            <label for="name">Name:</label>
            <input type="text" id="name" name="name"
                   value="Chintu" required>
            <br>

            <label for="address">Address:</label>
            <input type="text" id="address" name="address"
                   value="USA" required>
            <br>

            <button type="submit">Submit</button>

        </form>

    </div>

</body>
</html>-->

<center>
    <form action="addEmp">

        <table align="center">
            <tr>
                <td>No:</td>
                <td><input type="number" name="empId"/></td>
            </tr>

            <tr>
                <td>Name:</td>
                <td><input type="text" name="empName"/></td>
            </tr>

            <tr>
                <td>Address:</td>
                <td><input type="text" name="empAdd"/></td>
            </tr>

            <tr>
                <td><input type="reset" value="reset"/></td>
                <td><input type="submit" value="submit"/></td>
            </tr>
        </table>

    </form>
</center>