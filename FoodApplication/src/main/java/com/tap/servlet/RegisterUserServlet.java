package com.tap.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.tap.DAOimplements.UserDAOimplements;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterUserServlet extends HttpServlet{
	
	private UserDAOimplements userDAO = new UserDAOimplements();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String address = req.getParameter("address");
       

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password);
        user.setAddress(address);
      

        userDAO.addUser(user);

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h2>Congratulations " + username + ", you are registered successfully!</h2>");
        out.println("<a href='login.jsp'>Go to Login</a>");
    }
	
	

}
