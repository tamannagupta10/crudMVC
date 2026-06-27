<%@page import="dto.UserDTO"%>
<head>
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: 'Poppins', sans-serif;
            background: linear-gradient(to right, #6a11cb, #2575fc);
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            color: white;
        }

        .welcome-card {
            background: rgba(255, 255, 255, 0.1); /* Glass effect */
            backdrop-filter: blur(10px);
            padding: 50px 80px;
            border-radius: 20px;
            border: 1px solid rgba(255, 255, 255, 0.2);
            text-align: center;
            box-shadow: 0 15px 35px rgba(0, 0, 0, 0.2);
        }

        h1 {
            font-size: 3rem;
            margin-bottom: 10px;
            letter-spacing: 2px;
        }

        p {
            font-size: 1.2rem;
            opacity: 0.8;
        }

        .btn-logout {
            margin-top: 30px;
            display: inline-block;
            padding: 10px 30px;
            background: #ff4b2b;
            color: white;
            text-decoration: none;
            border-radius: 25px;
            transition: 0.3s;
        }

        .btn-logout:hover {
            background: #ff416c;
            transform: scale(1.05);
        }
    </style>
</head>
<body>
    <%
        UserDTO user =(UserDTO)session.getAttribute("userObj");
        session.getAttribute("userObj");
        String username=(String)session.getAttribute("username");
        if(user==null)
        {
          response.sendRedirect("login.html");
          return;
    }
    else
    {
    %>

    <div class="welcome-card">
        <h1>Welcome <%=user.getUsername()%>!</h1> 
        <table border="1">
            <tr>
                <th> ID </th>
                <th> Name </th>
                <th> Salary </th>
                <th> City </th>
            </tr>
            <tr>
                <td> <%= user.getEmpid()%></td>
                <td> <%= user.getUsername()%></td>
                <td> <%= user.getEmpsalary()%></td>
                <td> <%= user.getEmpcity()%></td> 
                        
            </tr>
         </table>               
        <p>You have successfully logged in.</p>
        <a href="logout.jsp" class="btn-logout">Logout</a>
        <a href="update.jsp" class="btn-logout">Update My Details</a>
    </div>
  <% } %>              

</body>