/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.DriverManager;
/**
 *
 * @author taman
 */
public class dbConnector 
{
    static Connection con=null;
    static Statement st=null;
    static
    {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Driver Loaded");
            
            con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db36","root","root");
            System.out.println("Connected");
            
            st=con.createStatement();
            
        } 
        catch (ClassNotFoundException | SQLException e) 
        {
            System.out.println(e);
        }   
    }   
    public static Statement getStatement()
    {
        return st;
    }
    public static Connection getConnection()
    {
        return con;
    }
}
