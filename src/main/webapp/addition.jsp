<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<input type='text' id='num1' name='num1' value='0'>
<input type='text' id='num2' name='num2' value='0'>
<br><p id='num3'></br>
<input type='button' value='add' onClick="f1()"/>
<input type='button' value='Display page' onClick="f2()"/>
<script>
        function f1() {
            var n1 = parseFloat(document.getElementById('num1').value);
            var n2 = parseFloat(document.getElementById('num2').value);
            var sum = n1 + n2;
            document.getElementById('num3').textContent = sum;
        }
        //Asynchrnous javascript to display page
        function f2(){
        	var xhttp=new XMLHttpRequest();
        	xhttp.onreadystatechange=function(){
        		//form based authentication
        		//digest authentication
        		//client
        		if(this.readyState==4 && this.status==200){
        			document.getElementById("num3").innerHTML=this.responseText;
        			
        		}
        	};
        	xhttp.open("GET","liststudent.jsp",true);
        	xhttp.send();
        	
        }
         
    </script>
</body>
</html>