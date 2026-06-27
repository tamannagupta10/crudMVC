/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package model;

import db.dbConnector;
import dto.UserDTO;
import javax.servlet.http.HttpServlet;
import java.sql.*;


public class LoginAuthenticator extends HttpServlet 
{
  public  boolean isLogin(UserDTO user)
   {
       String username=user.getUsername();
       String password=user.getPassword();
       String tablePassword="";
       try
       {
           Statement st=dbConnector.getStatement();
           String query="select * from emp where empname='"+username+"'";
           System.out.println("Query="+ query);
           ResultSet rs=st.executeQuery(query);
           if(rs.next())
                   {
                       tablePassword=rs.getString("emppassword");
                   }
           if(tablePassword.equals(user.getPassword()))
           {
               user.setEmpid(rs.getInt("empid"));
               user.setEmpcity(rs.getString("empcity"));
               user.setEmpsalary( rs.getDouble("empsalary"));
               return true;
           }
       } catch (SQLException e) {
           System.out.println(e);
      }
        return false;
   }
}
