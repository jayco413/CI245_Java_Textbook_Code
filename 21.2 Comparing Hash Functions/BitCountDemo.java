import java.security.MessageDigest;

public class BitCountDemo {

    public static void main(String[] args) throws Exception {
        byte[] before = MessageDigest.getInstance("SHA-256").digest("hello".getBytes());
        byte[] after = MessageDigest.getInstance("SHA-256").digest("helln".getBytes());

        int count = 0;
        for (int i = 0; i < before.length; i++) {
            count += Integer.bitCount((before[i] ^ after[i]) & 0xFF);
        }

        System.out.println(count);
    }
}
