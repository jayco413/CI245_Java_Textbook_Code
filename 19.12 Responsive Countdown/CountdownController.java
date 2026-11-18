import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class CountdownController {

    private static final int COUNT_FROM = 10;

    @FXML
    private Label lblCountdown;
    @FXML
    private Label lblClicks;
    @FXML
    private Button btnStart;

    private int clicks = 0;

    @FXML
    void btnStart_onClick(ActionEvent event) {
        btnStart.setDisable(true);
        // YOUR CODE HERE: count down from COUNT_FROM on a new daemon
        // thread, then show "Liftoff!" and enable btnStart again
    }

    @FXML
    void btnClickMe_onClick(ActionEvent event) {
        clicks++;
        lblClicks.setText("Clicks: " + clicks);
    }
}
