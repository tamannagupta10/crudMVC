package controller;

import db.dbConnector;
import dto.UserDTO;
import java.io.IOException;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class UpdatedChecker extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String city = request.getParameter("empcity");
        String salary = request.getParameter("empsalary");
        String password = request.getParameter("password");

        HttpSession session = request.getSession();
        UserDTO user = (UserDTO) session.getAttribute("userObj");

        try {
            Statement st = dbConnector.getStatement();
            
            String query = "UPDATE emp SET emppassword='"+password+"', empcity='"+city+"', empsalary='"+salary+"' WHERE empname='"+username+"'";
            
            int i = st.executeUpdate(query);

            if (i > 0) {
                user.setEmpcity(city);
                user.setEmpsalary(Double.parseDouble(salary));
                user.setPassword(password);
                
                response.sendRedirect("home.jsp?msg=UpdateSuccessful");
            } else {
                response.sendRedirect("update.jsp?msg=FailedToUpdate");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("update.jsp?msg=ErrorOccurred");
        }
    }
}