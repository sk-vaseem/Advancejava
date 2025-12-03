<%@page import="studentdetails.StudentDTO" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
StudentDTO ob=(StudentDTO) request.getAttribute("ob");
%>
<div><h1>Student</h1></div>

<div>
<table border='1'>
<form action="Studentcontroller" method='post'>
<tr>
<td> student Roll </td>
<td> <input type='text' name='a1' value='<%= ob.getSroll() %>'></td>
</tr>
 
<tr>
<td> First name </td>
<td> <input type='text' name='a2' value='<%= ob.getFirstname() %>'></td>
</tr>
 
<tr>
<td> lastname </td>
<td> <input type='text' name='a3' value='<%= ob.getLname() %>'></td>
</tr>
 
<tr>
<td> dob </td>
<td> <input type='date' name='a4' value='<%= ob.getDob() %>'></td>
</tr>
 
<tr>
<td> gender </td>
<td> <input type='radio' name='a5' value='m'>male
  <input type='radio' name='a5' value='f'>female</td>
</tr>
 
<tr>
<td>  </td>
<td> <input type='hidden' name='a6' value=''>edit</td>
</tr>
 
 
</form>
</table>
</div>
</body>
</html>
 