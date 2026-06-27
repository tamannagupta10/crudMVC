<%@page import="dto.UserDTO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Update Details</title>
    <style>
        body {
            margin: 0; padding: 0; display: flex; justify-content: center;
            align-items: center; height: 100vh;
            background: linear-gradient(to right, #6a11cb, #2575fc);
            font-family: 'Poppins', sans-serif; color: white;
        }
        .update-card {
            background: rgba(255, 255, 255, 0.1);
            backdrop-filter: blur(10px);
            padding: 40px; border-radius: 20px;
            border: 1px solid rgba(255, 255, 255, 0.2);
            width: 350px; text-align: center;
        }
        input {
            width: 100%; padding: 12px; margin: 10px 0;
            border-radius: 6px; border: none; box-sizing: border-box;
        }
        .btn-update {
            background-color: #008080; color: white;
            cursor: pointer; font-weight: bold; transition: 0.3s;
        }
        .btn-update:hover { background-color: #006666; }
    </style>
</head>
<body>
    <%
        UserDTO user = (UserDTO) session.getAttribute("userObj");
        if (user == null) {
            response.sendRedirect("login.html");
            return; 
        }
    %>

    <div class="update-card">
        <h2>Update Details</h2>
        <form action="UpdatedChecker" method="post">
            <input type="text" name="username" value="<%= user.getUsername() %>" readonly style="background: rgba(0,0,0,0.2); color: #ddd;">
            
            <input type="text" name="empcity" value="<%= user.getEmpcity() %>" placeholder="Enter New City" required>
            <input type="text" name="empsalary" value="<%= user.getEmpsalary() %>" placeholder="Enter New Salary" required>
            <input type="password" name="password" placeholder="Enter New Password" required>
            
            <input type="submit" class="btn-update" value="Save Changes">
        </form>
        <br>
        <a href="home.jsp" style="color: white; text-decoration: none; font-size: 13px;">← Back to Home</a>
    </div>
</body>
</html>