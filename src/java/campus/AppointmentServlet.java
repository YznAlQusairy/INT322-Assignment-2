package campus;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Set;

@WebServlet("/AppointmentServlet")
public class AppointmentServlet extends HttpServlet {
    private static final Set<String> DEPARTMENTS = Set.of(
            "General Medicine", "Dentistry", "Dermatology", "Pediatrics", "Ophthalmology"
    );
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String contextPath = request.getContextPath();
        String role = (String) request.getSession(false).getAttribute("authenticatedRole");
        if (!"PATIENT".equals(role)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Only patients can request appointments.");
            return;
        }

        String username = (String) request.getSession(false).getAttribute("authenticatedUser");
        String department = trim(request.getParameter("department"));
        String dateText = trim(request.getParameter("appointmentDate"));
        String symptoms = trim(request.getParameter("symptoms"));

        if (department == null || !DEPARTMENTS.contains(department)
                || dateText == null || symptoms == null
                || symptoms.length() < 5 || symptoms.length() > 1000) {
            response.sendRedirect(contextPath + "/PatientDashboard?error=invalid");
            return;
        }

        try {
            LocalDate appointmentDate = LocalDate.parse(dateText);
            if (appointmentDate.isBefore(LocalDate.now())) {
                response.sendRedirect(contextPath + "/PatientDashboard?error=date");
                return;
            }

            Appointment appointment = new Appointment(username, department, appointmentDate, symptoms);
            appointmentDAO.createAppointment(appointment);
            response.sendRedirect(contextPath + "/PatientDashboard?created=1");
        } catch (DateTimeParseException ex) {
            response.sendRedirect(contextPath + "/PatientDashboard?error=date");
        } catch (Exception ex) {
            getServletContext().log("Could not create appointment", ex);
            response.sendRedirect(contextPath + "/PatientDashboard?error=server");
        }
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }
}
