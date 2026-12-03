import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.TreeMap;

public class PasswordStore {

    public static final int MIN_LENGTH = 8;
    public static final int MAX_LENGTH = 32;
    public static final char LOWEST_ALLOWED = '!';
    public static final char HIGHEST_ALLOWED = '~';

    public static boolean isValidPassword(String password) {
        if (password.length() < MIN_LENGTH || password.length() > MAX_LENGTH) {
            return false;
        }
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (c < LOWEST_ALLOWED || c > HIGHEST_ALLOWED) {
                return false;
            }
        }
        return true;
    }

    private TreeMap<String, String> hashes = new TreeMap<>();
    private MessageDigest digest;

    public PasswordStore() throws NoSuchAlgorithmException {
        digest = MessageDigest.getInstance("SHA-256");
    }

    public boolean login(String username, String password) {
        String stored = hashes.get(username);
        return stored != null && stored.equals(hash(username, password));
    }

    public void register(String username, String password) {
        // YOUR CODE HERE: Section 21.4
    }

    public void restore(String username, String hash) {
        hashes.put(username, hash);
    }

    private String hash(String username, String password) {
        byte[] bytes = digest.digest((username + password).getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }
}
