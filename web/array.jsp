<%-- 
    Document   : array
    Created on : Sep 15, 2024, 3:49:53 PM
    Author     : Helios 16
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
        <%
    String a,b,c; Integer maxVal;  
    a = (String) request.getAttribute("a");
    b = (String) request.getAttribute("b");
    c = (String) request.getAttribute("c");
    maxVal = (Integer) request.getAttribute("maxVal");
    // Optionally, set attributes back to the request

    %>  
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <form action="ArrayServlet" method="POST">
            <p>Array = <input type="text" name="a" value="7 5 9 23 4 6 8 11"/>
            <p>Array1 = <a href="array.jsp"><input type="text" name="b" value="<%= b %>" /></a> 
            <p>Array1 = <a href="array.jsp"><input type="text" name="b" value="<%= b %>" /></a> 
            <p>Array2 = <a href="array.jsp"><input type="text" name="c" value="<%= c %>" /></a> 
            <p>Max value = <a href="array.jsp"><input type="text" name="maxVal" value="<%= maxVal %>" /></a> 
                    
            <p> <input type="Submit" value="Calculate"/>
        </form>
    </body>
</html>
