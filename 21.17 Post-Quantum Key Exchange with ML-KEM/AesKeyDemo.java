import java.security.GeneralSecurityException;
import java.security.KeyPairGenerator;
import javax.crypto.KEM;
import javax.crypto.SecretKey;

public class AesKeyDemo {

    public static void main(String[] args) throws GeneralSecurityException {
        KEM.Encapsulator encapsulator = KEM.getInstance("ML-KEM").newEncapsulator(
            KeyPairGenerator.getInstance("ML-KEM-768").generateKeyPair().getPublic());
        KEM.Encapsulated encapsulated = encapsulator.encapsulate(0, 32, "AES");
        SecretKey aesKey = encapsulated.key();
        System.out.println(aesKey.getAlgorithm() + " key, "
            + aesKey.getEncoded().length + " bytes");
    }
}
