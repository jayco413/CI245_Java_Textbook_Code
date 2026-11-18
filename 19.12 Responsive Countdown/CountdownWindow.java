public class CountdownWindow extends JavaFXWindow {

    @Override
    protected String getStageTitle() {
        return "Countdown";
    }

    public static void main(String[] args) {
        CountdownWindow cw = new CountdownWindow();
        cw.runAsStartUpWindow();
    }
}
