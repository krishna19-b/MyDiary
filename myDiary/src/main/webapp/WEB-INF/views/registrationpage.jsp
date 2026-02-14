<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>myDairy App</title>
<link rel="stylesheet" href="<c:url value='/resources/style/style.css'/>"/>
</head>
<body>
<div class="header">
  <div class="first">
  <img src="<c:url value='/resources/images/diary.jpg'/>" width="40" height="50"/>
  </div>

  <div class="second">Welcome To MyDiary App</div>
</div>
<br/>
<hr/>
<div class="bodypart">
   <div class="bodypart1"> <img src="<c:url value='/resources/images/diary.jpg'/>"/></div>
   <div class="bodypart2">
   <h1>REGISTER HERE</h1><br/><br/><br/>
   <form action="./saveuser" method="post">
 <label>username</label><input type="text" name="username" class="formcontrol"><br/><br/>
 <label>password</label><input type="password" name="password" class="formcontrol"><br/><br/>
  <button type="submit">REGISTER</button>
   </form>
   <br/><br/>
   Existing User? <a href="./home">Login</a> Here
   
   </div>
</div>
 
   
</body>
</html>