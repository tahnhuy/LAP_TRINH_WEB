package nhathuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

@WebServlet(urlPatterns = {"/dashboard-cookie"})
public class DashboardCookieServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String username = null;
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            username = Arrays.stream(cookies)
                    .filter(c -> "auth_user".equals(c.getName()))
                    .map(Cookie::getValue)
                    .findFirst()
                    .orElse(null);
        }

        try (PrintWriter out = response.getWriter()) {
            if (username == null) {
                out.println("<html><body>");
                out.println("<p>Bạn chưa đăng nhập (Cookie). <a href='" + request.getContextPath() + "/login-cookie.html'>Đăng nhập</a></p>");
                out.println("</body></html>");
                return;
            }

            out.println("<html><body>");
            out.println("<h3>Xin chào (Cookie): " + escapeHtml(username) + "</h3>");
            out.println("<form method='post' action='logout-cookie'><button type='submit'>Đăng xuất</button></form>");
            out.println("</body></html>");
        }
    }

    private String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}


