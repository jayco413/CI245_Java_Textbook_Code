import java.text.NumberFormat;
import javafx.concurrent.Task;
import javafx.concurrent.WorkerStateEvent;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

public class PrimeCounterController {

    private static final int LIMIT = 20000000;
    private static final int REPORT_EVERY = 100000;
    private static final NumberFormat withCommas =
        NumberFormat.getIntegerInstance();

    @FXML
    private ProgressBar pbProgress;
    @FXML
    private Label lblStatus;
    @FXML
    private Button btnStart;
    @FXML
    private Button btnCancel;

    private Task<Integer> task;

    private static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        if (n % 2 == 0) {
            return n == 2;
        }
        for (int d = 3; d * d <= n; d += 2) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }

    @FXML
    void btnStart_onClick(ActionEvent event) {
        task = new Task<Integer>() {
            @Override
            protected Integer call() {
                int count = 0;
                // YOUR CODE HERE: count the primes below LIMIT, stop
                // early if the task is canceled, and report progress
                // and a message every REPORT_EVERY numbers
                return count;
            }
        };

        // YOUR CODE HERE: bind the progress bar and the status label
        // to the task, and say what happens when it succeeds and when
        // it is canceled

        setRunning(true);
        Thread worker = new Thread(task);
        worker.setDaemon(true);
        worker.start();
    }

    @FXML
    void btnCancel_onClick(ActionEvent event) {
        // YOUR CODE HERE, ONE LINE OF CODE
    }

    private void setRunning(boolean running) {
        btnStart.setDisable(running);
        btnCancel.setDisable(!running);
    }
}
