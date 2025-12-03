<%@page import="advancejava1.AddDTO" %>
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
     AddDTO ob=new AddDTO();
     String msg="";
     if(request.getAttribute("result")!=null){
    	 ob=(AddDTO)(request.getAttribute("result"));
     }
     if(request.getAttribute("msg")!=null){
    	 msg=(String)(request.getAttribute("msg"));
     }
    %>
    <%= msg %>
    <h2>Add Two Numbers</h2>
    <form action="Addcontroller" method='post'>
        <label for='num1'>First Number:</label>
        <input type='number' id='num1' name='num1' value='<%= ob.getNum1() %>'>
        <br><br>
        <label for="num2">Second Number:</label>
        <input type='number' id='num2' name='num2' value='<%= ob.getNum2() %>'>
        <br><br>
        <label for='res'>result:</label>
        <input type='text' name='res' id='n3' value='<%= ob.getNum3() %>'>
         <input type='submit' value=' click to add'>
         </form>
 
        <!-- <button type='button' onclick='addNumbers()'>Submit</button>
    </form>
    <h3>Result: <span id='result'>ob.getNum3()</span></h3>

  <!-- <script>
        function addNumbers() {
            const n1 = parseFloat(document.getElementById('num1').value);
            const n2 = parseFloat(document.getElementById('num2').value);
            const sum = n1 + n2;
            document.getElementById('result').textContent = sum;
        }
    </script>  -->
</body>

</html>