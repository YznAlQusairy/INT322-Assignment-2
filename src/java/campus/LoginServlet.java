package campus;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String username = clean(request.getParameter("username"));
        String password = request.getParameter("password");

        if (username == null || username.length() > 50 || password == null || password.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=invalid");
            return;
        }

        try {
            User user = userDAO.authenticate(username, password);
            if (user == null) {
                response.sendRedirect(request.getContextPath() + "/login.jsp?error=invalid");
                return;
            }

            // Invalidate any previous session before creating the authenticated session.
            HttpSession oldSession = request.getSession(false);
            if (oldSession != null) {
                oldSession.invalidate();
            }
            HttpSession session = request.getSession(true);
            session.setAttribute("authenticatedUser", user.getUsername());
            session.setAttribute("authenticatedFullName", user.getFullName());
            session.setAttribute("authenticatedRole", user.getRole());
            session.setMaxInactiveInterval(20 * 60);

            if ("STAFF".equals(user.getRole())) {
                response.sendRedirect(request.getContextPath() + "/StaffPortal");
            } else {
                response.sendRedirect(request.getContextPath() + "/PatientDashboard");
            }
        } catch (SQLException ex) {
            getServletContext().log("Login database error", ex);
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=server");
        }
    }

    private String clean(String value) {
        return value == null ? null : value.trim();
    }
}
