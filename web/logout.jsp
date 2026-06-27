<%-- 
    Document   : logout
    Created on : 29-Dec-2025, 11:30:31 pm
    Author     : taman
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
            session.invalidate();
            response.sendRedirect("login.html"); 
        %>
    </body>
</html>
