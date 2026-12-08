import java.security.GeneralSecurityException;
import java.security.spec.KeySpec;
import javax.crypto.*;
import javax.crypto.spec.*;

public class AesCbcCipher {

    private SecretKey key;
    private IvParameterSpec iv;
    private String transformation;

    public AesCbcCipher(String password, String salt)
            throws GeneralSecurityException {
        transformation = "AES/CBC/PKCS5Padding";
        iv = new IvParameterSpec(new byte[16]);
        key = keyFromPassword(password, salt);
    }

    public byte[] encrypt(String plaintext) throws GeneralSecurityException {
        Cipher c = Cipher.getInstance(transformation);
        c.init(Cipher.ENCRYPT_MODE, key, iv);
        return c.doFinal(plaintext.getBytes());
    }

    public String decrypt(byte[] ciphertext) throws GeneralSecurityException {
        Cipher c = Cipher.getInstance(transformation);
        c.init(Cipher.DECRYPT_MODE, key, iv);
        return new String(c.doFinal(ciphertext));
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
