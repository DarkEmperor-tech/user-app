package com.example.userauth;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private Map<String, String> users;

    @Override
    public void init() {
        users = new HashMap<>();
        users.put("alice", "password1");
        users.put("bob", "password2");
        users.put("admin", "admin");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Login</title></head><body>");
        out.println("<h2>Login</h2>");
        out.println("<form method='post' action='login'>");
        out.println("Username: <input type='text' name='username'/><br/>");
        out.println("Password: <input type='password' name='password'/><br/>");
        out.println("<input type='submit' value='Login'/>");
        out.println("</form>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        if (username != null && password != null && users.containsKey(username) && password.equals(users.get(username))) {
            HttpSession session = request.getSession(true);
            session.setAttribute("user", username);
            Cookie userCookie = new Cookie("username", username);
            userCookie.setMaxAge(60 * 60);
            response.addCookie(userCookie);
            response.sendRedirect(request.getContextPath() + "/welcome");
        } else {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Login failed</title></head><body>");
            out.println("<h2>Invalid username or password</h2>");
            out.println("<a href='login'>Try again</a>");
            out.println("</body></html>");
        }
    }
}
