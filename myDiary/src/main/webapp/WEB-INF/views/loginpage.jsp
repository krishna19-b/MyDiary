<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@ page isELIgnored="false" %>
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
   <div class="bodypart1"> 
       <img src="<c:url value='/resources/images/diary.jpg'/>"/>
   </div>
   <div class="bodypart2">
       <h1>LOGIN HERE</h1><br/><br/><br/>

       <c:if test="${not empty error}">
           <div style="color:red; font-weight:bold; margin-bottom:10px;">
               ${error}
           </div>
       </c:if>

       <form action="./getuser" method="post">
           <label>Username</label>
           <input type="text" name="username" class="formcontrol "/><br/><br/>
           <label>Password</label>
           <input type="password" name="password" class="formcontrol"/><br/><br/>
           <button type="submit">LOGIN</button>
       </form>
       <br/><br/>
       New User? <a href="./register">Register</a> Here
   </div>
</div>
</body>
</html>
