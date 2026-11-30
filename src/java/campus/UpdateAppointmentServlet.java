package campus;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Set;

@WebServlet("/UpdateAppointmentServlet")
public class UpdateAppointmentServlet extends HttpServlet {
    private static final Set<String> STATUSES = Set.of("PENDING", "CONFIRMED", "COMPLETED");
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String contextPath = request.getContextPath();
        String idText = request.getParameter("appointmentId");
        String status = request.getParameter("status");

        if (idText == null || status == null || !STATUSES.contains(status)) {
            response.sendRedirect(contextPath + "/StaffPortal?error=invalid");
            return;
        }

        try {
            int appointmentId = Integer.parseInt(idText);
            if (appointmentId < 1 || !appointmentDAO.updateStatus(appointmentId, status)) {
                response.sendRedirect(contextPath + "/StaffPortal?error=notfound");
                return;
            }
            response.sendRedirect(contextPath + "/StaffPortal?updated=1");
        } catch (NumberFormatException ex) {
            response.sendRedirect(contextPath + "/StaffPortal?error=invalid");
        } catch (SQLException ex) {
            getServletContext().log("Could not update appointment status", ex);
            response.sendRedirect(contextPath + "/StaffPortal?error=server");
        }
    }
}
