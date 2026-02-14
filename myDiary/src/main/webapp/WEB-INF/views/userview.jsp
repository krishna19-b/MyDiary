<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page isELIgnored="false" %>
    
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Entry</title>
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
   <h1>View Details</h1><br/><br/><br/>
 <table class="userviewtable">
 <tr><td>Date:-</td><td><fmt:formatDate value='${entries.entrydate}' pattern='dd-MM-yyyy'/></td></tr>
 <tr><td>Description:-</td><td>${entries.description}</td></tr>
 
 </table>
<br/><br/>
<a href="./diarydetails"><button type="button">BACK TO HOME</button></a>
   
   </div>
</div>
 
   
</body>
</html>