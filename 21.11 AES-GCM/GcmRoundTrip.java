import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class GcmRoundTrip {

    public static void main(String[] args) throws GeneralSecurityException {
        SecretKey key = keyFromPassword("correct horse", "salt");   // Section 21.10

        byte[] iv = new byte[12];
        new SecureRandom().nextBytes(iv);                          // fresh every time

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(128, iv));
        byte[] sealed = cipher.doFinal("Attack at dawn".getBytes());

        cipher.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(128, iv));
        System.out.println(new String(cipher.doFinal(sealed)));
    }

    public static SecretKey keyFromPassword(String password, String salt)
            throws GeneralSecurityException {
        SecretKeyFactory factory =
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        KeySpec spec = new PBEKeySpec(
            password.toCharArray(), salt.getBytes(), 65536, 256);
        return new SecretKeySpec(factory.generateSecret(spec).getEncoded(), "AES");
    }
}
