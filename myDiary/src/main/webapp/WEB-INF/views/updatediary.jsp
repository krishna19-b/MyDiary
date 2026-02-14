<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page isELIgnored="false" %>
     <%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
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
   <h1>update diary</h1><br/><br/><br/>
<form action="./updatediary" method="post">
    <input type="hidden" name="id" value="${entries.id}" />
    <input type="hidden" name="entrydate" value="<fmt:formatDate value='${entries.entrydate}' pattern='yyyy-MM-dd'/>" />

    <label>Date</label>
    <input type="text" value="<fmt:formatDate value='${entries.entrydate}' pattern='dd-MM-yyyy'/>" readonly class="formcontrol"><br/><br/>

    Description <textarea rows="10" cols="30" name="description">${entries.description}</textarea><br/><br/>
    <button type="submit">Update Diary</button>
</form>


   <br/><br/>

   
   </div>
</div>
 
   
</body>
</html>