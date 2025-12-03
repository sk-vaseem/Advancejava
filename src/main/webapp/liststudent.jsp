<%@page import="java.util.*" %>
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
<%List<StudentDTO> l1=new ArrayList();
String msg="";
if(request.getAttribute("result")!=null){
	l1=(List<StudentDTO>)request.getAttribute("result");
}
if(request.getAttribute("msg")!=null){
	msg=(String)request.getAttribute("msg");
}
%>
<table border='1'>
<tr><th>Student ROll</th>
<th>First Name</th>
<th>Last Name</th>
<th>Dob</th>
<th>Gender</th>
<th>edit</th>
<th>delete</th>
</tr>
<%
for(StudentDTO x:l1){
%>
<tr><td><%=x.getSroll() %></td>
<td><%=x.getFirstname() %></td>
<td><%=x.getLname() %></td>
<td><%=x.getDob() %></td>
<td><%=x.getGender() %></td>
<td><a href='edit.jsp?ob=x'>edit</a></td>
  <td><a href='delete.jsp?ob=x'>delete</a></td>
 
</tr>
<%}%>


</table>

</body>
</html>