package campus;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

@WebServlet("/PatientDashboard")
public class PatientDashboardServlet extends HttpServlet {
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String role = (String) request.getSession(false).getAttribute("authenticatedRole");
        if (!"PATIENT".equals(role)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Patient access only.");
            return;
        }

        String username = (String) request.getSession(false).getAttribute("authenticatedUser");
        try {
            List<Appointment> appointments = appointmentDAO.getAppointmentsByPatient(username);
            request.setAttribute("appointments", appointments);
        } catch (SQLException ex) {
            getServletContext().log("Could not load patient appointments", ex);
            request.setAttribute("appointments", Collections.emptyList());
            request.setAttribute("databaseError", true);
        }

        request.getRequestDispatcher("/WEB-INF/views/patient_dashboard.jsp").forward(request, response);
    }
}
