package gui;

import businesslogic.*;
import datarecords.User;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import persistence.PersistenceDatabaseException;

import java.util.function.Supplier;

public class GlobalDiscountCreationController {
    private final Supplier<SceneManager> sceneManagerSupplier;
    BusinessLogic businessLogic;
    AuthenticationManager authenticationManager;
    FinanceManager financeManager;

    @FXML
    private TextField percentageTextField;
    @FXML
    private DatePicker fromDatePicker;
    @FXML
    private DatePicker toDatePicker;
    @FXML
    private Label errorLabel;

    @FXML
    public void initialize() {

    }

    public GlobalDiscountCreationController(Supplier<SceneManager> sceneManagerSupplier, BusinessLogic businessLogic) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.businessLogic = businessLogic;
        this.authenticationManager = businessLogic.getAuthenticationManager();
        this.financeManager = businessLogic.getFinanceManager();
    }

    public void switchToFinanceMenu() {
        sceneManagerSupplier.get().changeScene("financeMenu");
    }

    public void addGlobalDiscount() {
        errorLabel.setStyle("-fx-text-fill: red;");
        User user = authenticationManager.user();
        if (percentageTextField.getText().isEmpty() || fromDatePicker.getValue() == null || toDatePicker.getValue() == null) {
            errorLabel.setText("All of the fields must be filled out, with the right format!");
            return;
        }
        try {
            financeManager.insertGlobalDiscount(percentageTextField.getText(), fromDatePicker.getValue(), toDatePicker.getValue(), user.employee);
            errorLabel.setStyle("-fx-text-fill: green;");
            errorLabel.setText("saved!");
        } catch (NumberFormatException e) {
            errorLabel.setText("You inserted the wrong type in the fields");
        } catch (NumberToHighException e) {
            errorLabel.setText(e.getMessage());
        } catch (NegativeNumberException e) {
            errorLabel.setText(e.getMessage());
        } catch (DateWrongOrderException e) {
            errorLabel.setText(e.getMessage());
        } catch (PersistenceDatabaseException e) {
            errorLabel.setText("Could not save the data!");
        }

    }
}
