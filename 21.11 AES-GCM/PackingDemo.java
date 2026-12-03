import java.util.Arrays;

public class PackingDemo {

    public static void main(String[] args) {
        byte[] iv = {1, 2, 3};
        byte[] sealed = {4, 5, 6, 7};

        byte[] message = new byte[iv.length + sealed.length];
        System.arraycopy(iv, 0, message, 0, iv.length);
        System.arraycopy(sealed, 0, message, iv.length, sealed.length);

        byte[] ivBack = Arrays.copyOfRange(message, 0, iv.length);
        byte[] sealedBack = Arrays.copyOfRange(message, iv.length, message.length);

        System.out.println(message.length + " bytes");
        System.out.println(Arrays.equals(iv, ivBack) + " "
                + Arrays.equals(sealed, sealedBack));
    }
}
