public class PadKey {

    public static void main(String[] args) {
        System.out.println(padKey("shortkey"));
    }

    private static String padKey(String key) {
        if (key.length() >= 24) {
            return key.substring(0, 24);
        }
        StringBuilder sb = new StringBuilder(key);
        while (sb.length() < 24) {
            sb.append('0');
        }
        return sb.toString();
    }
}
