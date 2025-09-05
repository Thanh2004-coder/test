<%-- 
    Document   : sum1
    Created on : Jan 4, 2024, 8:18:19 AM
    Author     : admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <%
      String sa,sb;
      sa = request.getParameter("a").trim();
      sb = request.getParameter("b").trim();
      int a,b,c;
      a = Integer.parseInt(sa);
      b = Integer.parseInt(sb);
      c = a+b;
    %>    
    <body>
        <form action="#" method="POST">
            <p> a = <input type="text" name="a" value="<%=a%>"/>
            <p> b = <input type="text" name="b" value="<%=b%>"/>
            <p> c = <input type="text" name="c" value="<%=c%>"/>
            <p> <input type="submit" value="SUM"/>
        </form>
    </body>
</html>
