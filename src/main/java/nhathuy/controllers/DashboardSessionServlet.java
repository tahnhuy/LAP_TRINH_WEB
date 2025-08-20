package nhathuy.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = {"/dashboard-session"})
public class DashboardSessionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        HttpSession session = request.getSession(false);
        String username = (session != null) ? (String) session.getAttribute("authenticatedUser") : null;

        try (PrintWriter out = response.getWriter()) {
            if (username == null) {
                out.println("<html><body>");
                out.println("<p>Bạn chưa đăng nhập (Session). <a href='" + request.getContextPath() + "/login-session.html'>Đăng nhập</a></p>");
                out.println("</body></html>");
                return;
            }

            out.println("<html><body>");
            out.println("<h3>Xin chào (Session): " + escapeHtml(username) + "</h3>");
            out.println("<form method='post' action='logout-session'><button type='submit'>Đăng xuất</button></form>");
            out.println("</body></html>");
        }
    }

    private String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}


