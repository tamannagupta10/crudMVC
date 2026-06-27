/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dto.UserDTO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.LoginAuthenticator;

/**
 *
 * @author taman
 */
public class LoginChecker extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException 
    {
        response.sendRedirect("login.html");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException 
    {
        String username=request.getParameter("username");
        String password=request.getParameter("password");
        
        UserDTO user=new UserDTO();
        user.setPassword(password);
        user.setUsername(username);
        
        LoginAuthenticator authenticator = new LoginAuthenticator();
        boolean login=authenticator.isLogin(user);
        
        if(login)
        {
            HttpSession session=request.getSession(true);
            session.setAttribute("userObj",user);
            response.sendRedirect("home.jsp");
        }
        else
        {
            response.sendRedirect("login.html");
        }
    }

}
