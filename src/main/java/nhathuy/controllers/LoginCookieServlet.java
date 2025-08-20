package nhathuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(urlPatterns = {"/login-cookie"})
public class LoginCookieServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        final String username = request.getParameter("username");
        final String password = request.getParameter("password");

        if (isValidCredential(username, password)) {
            Cookie userCookie = new Cookie("auth_user", username);
            userCookie.setHttpOnly(true);
            userCookie.setPath(request.getContextPath().isEmpty() ? "/" : request.getContextPath());
            userCookie.setMaxAge(7 * 24 * 60 * 60);
            response.addCookie(userCookie);
            response.sendRedirect(request.getContextPath() + "/dashboard-cookie");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/login-cookie.html");
    }

    private boolean isValidCredential(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        return "nhathuy".equals(username) && "123456".equals(password);
    }
}


