<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Failed</title>
</head>
<body>

<div style="text-align:center; margin-top:100px;">

    <h1 style="color:red;">Login details entered wrong!</h1>
    <br><br>

    <form action="./home" method="post" style="display:inline;">
        <button type="submit">Login</button>
    </form>

    <form action="./register" method="post" style="display:inline; margin-left:50px;">
        <button type="submit">Register</button>
    </form>

</div>

</body>
</html>
