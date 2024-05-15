package gui;

import businesslogic.BusinessLogic;
import datarecords.User;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import persistence.PersistenceDatabaseException;

import java.util.function.Supplier;

public class LoginController {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final BusinessLogic businessLogic;

    @FXML
    private TextField employeeID;
    @FXML
    private PasswordField employeePassword;

    public LoginController(Supplier<SceneManager> sceneManagerSupplier, BusinessLogic businessLogic) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.businessLogic = businessLogic;
    }

    public void login() {
        User user;

        String id = employeeID.getText();
        String password = employeePassword.getText();

        if (id.isEmpty()) {
            gui.Notifications.notifyError("Please input your ID");
            return;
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
