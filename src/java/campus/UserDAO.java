package campus;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {
    /** Returns the user only when the username and salted SHA-256 password match. */
    public User authenticate(String username, String password) throws SQLException {
        String sql = "SELECT user_id, username, password_hash, full_name, role "
                + "FROM users WHERE username = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }

                String storedHash = result.getString("password_hash");
                if (!PasswordUtil.matches(password, storedHash)) {
                    return null;
                }

                return new User(
                        result.getInt("user_id"),
                        result.getString("username"),
                        result.getString("full_name"),
                        result.getString("role")
                );
            }
        }
    }
}
