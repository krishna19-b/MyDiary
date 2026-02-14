<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page isELIgnored="false" %>
    
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
 
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>myDairy</title>
<link rel="stylesheet" href="<c:url value='/resources/style/style.css'/>"/>
</head>
<body>
<div class="header">
  <div class="first">
  <img src="<c:url value='/resources/images/diary.jpg'/>" width="40" height="50"/>
  </div>
 <div class="second">MyDiary App</div>
</div>
<br/><hr/><br/>
<div class="userhome">
Welcome  <span style="color:skyblue;">${user.username}</span>
<a href="./signout" style="color:red; float:right;padding-right:20px;">Signout</a>
 </div>
 <br/><br/><br/>
 <span class="heading">List of past Entries</span>
 <a href="./addentry"> <button type="button" class="addbutton">Add Entry</button></a>
 <br/><br/>
 <table border=1 style="text-align:center;">
 <tr style="height:50px; font-size:30px;">
  <th>Date</th>
  <th colspan="3">Actions</th>
  </tr>
  <c:if test="${entrieslist.size()==0}">
  <tr> <td colspan="4" style="font-size:20px;color:green; text-align:center;height:50px;">User not added any Diary entries still now</td></tr>
  </c:if>
  <c:forEach items="${entrieslist}" var="e">
  <tr>
  <td>
    <fmt:formatDate value="${e.entrydate}" pattern="dd-MM-yyyy"/>
</td>

  <td><a href="./view?id=${e.id }">view</a></td>
  <td><a href="./updateuser?id=${e.id}">update</a></td>
  <td><a href="./deletediary?id=${e.id }">delete</a></td>
  </tr>
   </c:forEach>
 </table>
</body>
</html>