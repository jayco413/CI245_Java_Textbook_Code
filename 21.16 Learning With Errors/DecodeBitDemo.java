public class DecodeBitDemo {

    public static int decodeBit(int w, int q) {
        int distanceToZero = Math.min(w, q - w);
        int distanceToHalf = Math.abs(w - q / 2);
        return distanceToHalf < distanceToZero ? 1 : 0;
    }

    public static void main(String[] args) {
        System.out.println(decodeBit(3, 97) + " " + decodeBit(95, 97));
        System.out.println(decodeBit(45, 97) + " " + decodeBit(52, 97));
    }
}
