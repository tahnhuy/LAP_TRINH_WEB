package nhathuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(urlPatterns = {"/login-session"})
public class LoginSessionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        final String username = request.getParameter("username");
        final String password = request.getParameter("password");

        if (isValidCredential(username, password)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("authenticatedUser", username);
            response.sendRedirect(request.getContextPath() + "/dashboard-session");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/login-session.html");
    }

    private boolean isValidCredential(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        return "nhathuy".equals(username) && "123456".equals(password);
    }
}


