package edu.grossmont;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class TestServlet extends HttpServlet {
    /**
     * This is main entry that listens for callers from
     * @param request
     * @param response
     */
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get query string value from incomine request
        String sUsername = request.getParameter("username");
        String sPassword = request.getParameter("password");
        PrintWriter out = response.getWriter();

        if(sUsername.equals("tim")){
            if(sPassword.equals("test")){
                out.println("Login Correct!");
            } else {
                out.println("Login Incorrect!");
            }
        } else {
            out.println("username is invalid!");
        }

    }
}
