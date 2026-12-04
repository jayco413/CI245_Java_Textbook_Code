import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Arrays;
import javax.crypto.KEM;
import javax.crypto.SecretKey;

public class KemRoundTrip {

    public static void main(String[] args) throws GeneralSecurityException {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("ML-KEM-768");
        KeyPair alice = generator.generateKeyPair();

        KEM kem = KEM.getInstance("ML-KEM");
        KEM.Encapsulator encapsulator = kem.newEncapsulator(alice.getPublic());
        KEM.Encapsulated encapsulated = encapsulator.encapsulate();
        SecretKey bobSecret = encapsulated.key();
        byte[] encapsulation = encapsulated.encapsulation();

        KEM.Decapsulator decapsulator = kem.newDecapsulator(alice.getPrivate());
        SecretKey aliceSecret = decapsulator.decapsulate(encapsulation);

        System.out.println("Public key: " + alice.getPublic().getEncoded().length
            + " bytes");
        System.out.println("Encapsulation: " + encapsulation.length + " bytes");
        System.out.println("Shared secret: " + bobSecret.getEncoded().length + " bytes");
        System.out.println("Both secrets match: "
            + Arrays.equals(aliceSecret.getEncoded(), bobSecret.getEncoded()));
    }
}
