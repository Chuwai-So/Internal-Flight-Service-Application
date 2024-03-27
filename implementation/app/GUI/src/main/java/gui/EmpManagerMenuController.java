package gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.util.function.Supplier;


/**
 * Just for demo purposes, Controller of other view (empManagerMenu.fxml).
 *
 * @author Informatics Fontys Venlo
 */
class EmpManagerMenuController {

    private final Supplier<SceneManager> sceneManagerSupplier;
    @FXML
    private Button secondaryButton;
    @FXML
    private Button createAccountButton;
    @FXML
    private Button toEmployeeManagementMenuButton;
    @FXML
    private Label prevLabel;

    public EmpManagerMenuController(Supplier<SceneManager> sceneManagerSupplier) {
        this.sceneManagerSupplier = sceneManagerSupplier;
    }

    @FXML
    private void switchToPrimary() {
        sceneManagerSupplier.get().changeScene("customerView");
    }

    @FXML
    private void switchToEmpManagerMenu() {
        sceneManagerSupplier.get().changeScene("empManagerMenu");
    }

    @FXML
    private void switchToCreateAccount() {
        sceneManagerSupplier.get().changeScene("createAccountMenu");
    }

    public void setPreviousView(String view) {
        prevLabel.setText(view);
    }
}