package gui;

import businesslogic.BusinessLogic;
import datarecords.User;
import businesslogic.EmployeeManager;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import persistence.PersistenceDatabaseException;
import javafx.scene.text.Text;

import java.util.function.Supplier;

public class LoginController {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final EmployeeManager employeeManager;

    @FXML
    private TextField inputEmployeeID;
    @FXML
    private PasswordField inputEmployeePassword;

    public LoginController(Supplier<SceneManager> sceneManagerSupplier, EmployeeManager employeeManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.employeeManager = employeeManager;
    }

    @FXML
    public void initialize() {
    }

        String id = inputEmployeeID.getText();
        String password = inputEmployeePassword.getText();

        if (id.isEmpty()) {
            gui.Notifications.notifyError("Please input your ID");
            return;
        }
    }

        if (password.isEmpty()) {
            gui.Notifications.notifyError("Please input your Password");
            return;
        }

        try {
            user = new User(Integer.parseInt(id), password);
        } catch (NumberFormatException e) {
            gui.Notifications.notifyError("Please input a valid ID");
            return;
        }

        try {
            businessLogic.getAuthenticationManager().login(user);
        } catch (PersistenceDatabaseException e) {
            gui.Notifications.notifyError("Invalid credentials");
            return;
        }

        sceneManagerSupplier.get().changeScene("home");
    }

}
