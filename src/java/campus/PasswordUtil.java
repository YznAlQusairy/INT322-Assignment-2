package campus;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;

/**
 * Salted SHA-256 password hashing using only the Java standard library.
 * The stored value format is: SHA-256$base64Salt$hexDigest.
 */
public final class PasswordUtil {
    private static final String ALGORITHM = "SHA-256";
    private static final int SALT_LENGTH = 16;
    private static final SecureRandom RANDOM = new SecureRandom();

    private PasswordUtil() {
    }

    public static String hash(String plainTextPassword) {
        if (plainTextPassword == null) {
            throw new IllegalArgumentException("Password cannot be null.");
        }

        byte[] salt = new byte[SALT_LENGTH];
        RANDOM.nextBytes(salt);
        byte[] digest = digest(salt, plainTextPassword);

        return ALGORITHM + "$"
                + Base64.getEncoder().withoutPadding().encodeToString(salt) + "$"
                + HexFormat.of().formatHex(digest);
    }

    public static boolean matches(String plainTextPassword, String storedHash) {
        if (plainTextPassword == null || storedHash == null || storedHash.isBlank()) {
            return false;
        }

        try {
            String[] parts = storedHash.split("\\$", 3);
            if (parts.length != 3 || !ALGORITHM.equals(parts[0])) {
                return false;
            }

            byte[] salt = Base64.getDecoder().decode(parts[1]);
            byte[] expectedDigest = HexFormat.of().parseHex(parts[2]);
            byte[] actualDigest = digest(salt, plainTextPassword);
            return MessageDigest.isEqual(expectedDigest, actualDigest);
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    private static byte[] digest(byte[] salt, String password) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(ALGORITHM);
            messageDigest.update(salt);
            return messageDigest.digest(password.getBytes(StandardCharsets.UTF_8));
        } catch (java.security.NoSuchAlgorithmException ex) {
            throw new IllegalStateException(ALGORITHM + " is not available in this Java runtime.", ex);
        }
    }
}
