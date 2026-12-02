import java.security.MessageDigest;

public class AlgorithmLoopDemo {

    public static void main(String[] args) throws Exception {
        String input = "hello";

        String[] algorithms = {"MD5", "SHA-1", "SHA-256", "SHA-512", "SHA3-256"};
        for (String algorithm : algorithms) {
            byte[] digest = MessageDigest.getInstance(algorithm).digest(input.getBytes());
            System.out.println(algorithm + ": " + digest.length * 8 + " bits");
        }
    }
}
