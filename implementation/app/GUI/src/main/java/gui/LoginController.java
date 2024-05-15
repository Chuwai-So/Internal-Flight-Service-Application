package gui;

import businesslogic.BusinessLogic;
import businesslogic.EmployeeManager;
import datarecords.User;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import org.controlsfx.control.Notifications;
import persistence.PersistenceDatabaseConnectionException;
import persistence.PersistenceDatabaseException;

import java.util.function.Supplier;
import java.util.regex.Pattern;

public class LoginController {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final BusinessLogic businessLogic;

    @FXML private TextField employeeID;
    @FXML private PasswordField employeePassword;

    public LoginController(Supplier<SceneManager> sceneManagerSupplier, BusinessLogic businessLogic) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.businessLogic = businessLogic;
    }

    public void login() {
        User user;

        String id = employeeID.getText();
        String password = employeePassword.getText();

        if (id.isEmpty()) {
            Notifications notifications = Notifications.create();
            notifications.text("Please input your employee ID");
            notifications.showError();
            return;
        }

        if (password.isEmpty()) {
            Notifications notifications = Notifications.create();
            notifications.text("Please input your Password");
            notifications.showError();
            return;
        }

        try {
            user = new User(Integer.parseInt(id), password);
        } catch (NumberFormatException e) {
            Notifications notifications = Notifications.create();
            notifications.text("Please input a valid ID");
            notifications.showError();
            return;
        }

        try {
            businessLogic.getPersistence().getDatabaseProvider().establishConnectionAuthenticated(user);
        } catch (PersistenceDatabaseException e) {
            Notifications notifications = Notifications.create();
            notifications.text("Invalid credentials");
            notifications.showError();
            return;
        }

        sceneManagerSupplier.get().changeScene("customerView");
    }
}
