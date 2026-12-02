import java.security.MessageDigest;

public class TruncateHashDemo {

    public static void main(String[] args) throws Exception {
        byte[] digest = MessageDigest.getInstance("SHA-256").digest("message 0".getBytes());

        int truncated = ((digest[0] & 0xFF) << 24)
                | ((digest[1] & 0xFF) << 16)
                | ((digest[2] & 0xFF) << 8)
                | (digest[3] & 0xFF);

        System.out.printf("%08X%n", truncated);
    }
}
