import java.io.FileNotFoundException;
import java.security.NoSuchAlgorithmException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    private PasswordFile passwordFile = new PasswordFile("passwords.txt");
    private PasswordStore store;

    @FXML
    private Button btnLogIn;
    @FXML
    private Button btnRegister;
    @FXML
    private Label lblStatus;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private TextField txtUsername;

    @FXML
    void initialize() {
        try {
            store = new PasswordStore();
            passwordFile.load(store);
            // YOUR CODE HERE: say how many accounts were loaded
        } catch (NoSuchAlgorithmException ex) {
            disable("This Java has no SHA-256.");
        } catch (FileNotFoundException ex) {
            disable("Could not read passwords.txt.");
        }
    }

    @FXML
    void btnRegister_onClick(ActionEvent event) {
        try {
            store.register(txtUsername.getText(), txtPassword.getText());
        } catch (IllegalArgumentException ex) {
            lblStatus.setText("Rejected: " + ex.getMessage());
            return;
        }
        // YOUR CODE HERE: save the store and report the registration
    }

    @FXML
    void btnLogIn_onClick(ActionEvent event) {
        // YOUR CODE HERE
    }

    private void disable(String message) {
        btnRegister.setDisable(true);
        btnLogIn.setDisable(true);
        lblStatus.setText(message);
    }
}
