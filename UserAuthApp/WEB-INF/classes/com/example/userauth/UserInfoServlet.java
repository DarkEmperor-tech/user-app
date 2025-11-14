package com.example.userauth;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/userinfo")
public class UserInfoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        String username = null;
        if (session != null) {
            Object value = session.getAttribute("user");
            if (value instanceof String) {
                username = (String) value;
            }
        }
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>User info</title></head><body>");
        if (username != null) {
            out.println("<h2>User info</h2>");
            out.println("<p>Username: " + username + "</p>");
            out.println("<p>Session id: " + session.getId() + "</p>");
        } else {
            out.println("<h2>No user in session</h2>");
            out.println("<a href='login'>Go to login</a>");
        }
        out.println("</body></html>");
    }
}
