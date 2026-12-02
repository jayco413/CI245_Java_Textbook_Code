public class ExactProbabilityDemo {

    public static void main(String[] args) {
        int people = 23;

        double allDifferent = 1.0;
        for (int k = 0; k < people; k++) {
            allDifferent *= (double) (365 - k) / 365;
        }
        double exact = 1.0 - allDifferent;

        System.out.println(exact);
    }
}
