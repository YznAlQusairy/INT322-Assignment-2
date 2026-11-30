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

@WebServlet("/StaffPortal")
public class StaffPortalServlet extends HttpServlet {
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Appointment> appointments = appointmentDAO.getAllAppointments();
            request.setAttribute("appointments", appointments);
        } catch (SQLException ex) {
            getServletContext().log("Could not load staff appointment queue", ex);
            request.setAttribute("appointments", Collections.emptyList());
            request.setAttribute("databaseError", true);
        }
        request.getRequestDispatcher("/WEB-INF/views/staff_portal.jsp").forward(request, response);
    }
}
