package campus;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** All appointment database operations are kept in this DAO. */
public class AppointmentDAO {
    private static final Set<String> ALLOWED_STATUSES =
            Set.of("PENDING", "CONFIRMED", "COMPLETED");

    /** Inserts an appointment and returns its generated database ID. */
    public int createAppointment(Appointment appointment) throws SQLException {
        String sql = "INSERT INTO appointments "
                + "(patient_username, department, appointment_date, symptoms, status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, appointment.getPatientUsername());
            statement.setString(2, appointment.getDepartment());
            statement.setDate(3, Date.valueOf(appointment.getAppointmentDate()));
            statement.setString(4, appointment.getSymptoms());
            statement.setString(5, "PENDING");

            int affectedRows = statement.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating appointment failed; no row was inserted.");
            }

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        throw new SQLException("Creating appointment failed; no ID was returned.");
    }

    /** Returns the signed-in patient's appointment history, newest appointment first. */
    public List<Appointment> getAppointmentsByPatient(String patientUsername) throws SQLException {
        String sql = "SELECT appointment_id, patient_username, department, appointment_date, symptoms, status "
                + "FROM appointments WHERE patient_username = ? "
                + "ORDER BY appointment_date DESC, appointment_id DESC";
        List<Appointment> appointments = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, patientUsername);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    appointments.add(mapAppointment(result));
                }
            }
        }
        return appointments;
    }

    /** Returns the full queue for authorized medical staff. */
    public List<Appointment> getAllAppointments() throws SQLException {
        String sql = "SELECT appointment_id, patient_username, department, appointment_date, symptoms, status "
                + "FROM appointments ORDER BY "
                + "CASE status WHEN 'PENDING' THEN 1 WHEN 'CONFIRMED' THEN 2 ELSE 3 END, "
                + "appointment_date ASC, appointment_id ASC";
        List<Appointment> appointments = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                appointments.add(mapAppointment(result));
            }
        }
        return appointments;
    }

    /** Updates a status only when it is one of the three permitted values. */
    public boolean updateStatus(int appointmentId, String status) throws SQLException {
        if (!ALLOWED_STATUSES.contains(status)) {
            throw new IllegalArgumentException("Invalid appointment status.");
        }

        String sql = "UPDATE appointments SET status = ? WHERE appointment_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, status);
            statement.setInt(2, appointmentId);
            return statement.executeUpdate() == 1;
        }
    }

    private Appointment mapAppointment(ResultSet result) throws SQLException {
        Appointment appointment = new Appointment();
        appointment.setAppointmentId(result.getInt("appointment_id"));
        appointment.setPatientUsername(result.getString("patient_username"));
        appointment.setDepartment(result.getString("department"));
        Date sqlDate = result.getDate("appointment_date");
        appointment.setAppointmentDate(sqlDate == null ? null : sqlDate.toLocalDate());
        appointment.setSymptoms(result.getString("symptoms"));
        appointment.setStatus(result.getString("status"));
        return appointment;
    }
}
