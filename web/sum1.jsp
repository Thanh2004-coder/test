<%-- 
    Document   : sum1
    Created on : Jan 4, 2024, 8:18:19 AM
    Author     : admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
        <%
          
    Integer a = (Integer) request.getAttribute("a");
    Integer b = (Integer) request.getAttribute("b");
    Integer c = (Integer) request.getAttribute("c");
    Integer Result= (Integer) request.getAttribute("Result");


    // Optionally, set attributes back to the request

    %>  
<html>

    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
  
    <body>
        <form method="post" action="sum">
<p> a = <input type="text" name="a"/></p>
            <p> b = <input type="text" name="b"/></p>
            <select name="c">
                <option value="+">+</option>
                <option value="-">-</option>
                <option value="*">*</option>
                <option value="/">/</option>
            </select>
            <p> Result = <input type="text" name="c" value="${Result}" readonly/></p>
            <p><input type="submit" value="Calculate"/></p>
    </body>
</html>
