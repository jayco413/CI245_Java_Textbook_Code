public class PrimeCounterWindow extends JavaFXWindow {

    @Override
    protected String getStageTitle() {
        return "Prime Counter";
    }

    public static void main(String[] args) {
        PrimeCounterWindow pcw = new PrimeCounterWindow();
        pcw.runAsStartUpWindow();
    }
}
