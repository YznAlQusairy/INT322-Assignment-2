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

/** Authentication filter: protected routes require an authenticated session. */
@WebFilter(
        filterName = "SecurityFilter",
        urlPatterns = {
                "/PatientDashboard", "/patient_dashboard.jsp",
                "/StaffPortal", "/staff_portal.jsp",
                "/WEB-INF/views/patient_dashboard.jsp", "/WEB-INF/views/staff_portal.jsp",
                "/AppointmentServlet", "/UpdateAppointmentServlet"
        },
        dispatcherTypes = {DispatcherType.REQUEST, DispatcherType.FORWARD}
)
public class SecurityFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        Object authenticatedUser = session == null ? null : session.getAttribute("authenticatedUser");
        if (authenticatedUser == null) {
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp?error=auth");
            return;
        }
        chain.doFilter(request, response);
    }
}
