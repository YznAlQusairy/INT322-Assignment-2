package campus;
import jakarta.servlet.DispatcherType;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/** Authorization filter: only users with STAFF role can access staff routes. */
@WebFilter(
        filterName = "RoleAuthorizationFilter",
        urlPatterns = {"/StaffPortal", "/staff_portal.jsp",
                "/WEB-INF/views/staff_portal.jsp", "/UpdateAppointmentServlet"},
        dispatcherTypes = {DispatcherType.REQUEST, DispatcherType.FORWARD}
)
public class RoleAuthorizationFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        if (session == null || session.getAttribute("authenticatedUser") == null) {
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp?error=auth");
            return;
        }

        String role = (String) session.getAttribute("authenticatedRole");
        if (!"STAFF".equals(role)) {
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "403 Forbidden: staff permissions are required for this page.");
            return;
        }
        chain.doFilter(request, response);
    }
}
