package gui;

import businesslogic.EmployeeManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.util.function.Supplier;

public class LoginController {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final EmployeeManager employeeManager;

    @FXML private TextField loginInputUsername;
    @FXML private TextField loginInputPassword;
    @FXML private Button loginSubmitButton;
    @FXML private Label loginErrorResult;

    public LoginController(Supplier<SceneManager> sceneManagerSupplier, EmployeeManager employeeManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.employeeManager = employeeManager;
    }

    @FXML
    public void initialize() {
    }

    public void loginAction() {
        String username = loginInputUsername.getText();
        String password = loginInputPassword.getText();

        if (username.isBlank() && password.isBlank()) {
            loginErrorResult.setText("Fields are empty!");
        } else {
            System.out.println("Input: " + username + ", " + password);
            this.switchToPrimary();
        }
    }

    @FXML
    private void switchToPrimary() {
        sceneManagerSupplier.get().changeScene("customerView");
    }

}
