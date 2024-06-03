package gui;

import businesslogic.AuthenticationManager;
import businesslogic.BusinessLogic;
import businesslogic.FinanceManager;
import datarecords.User;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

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
        User user = authenticationManager.user();
        if (percentageTextField.getText().isEmpty() || fromDatePicker.getValue() == null || toDatePicker.getValue() == null) {
            System.out.println("You must fill out all the fields");
            return;
        }
        financeManager.insertGlobalDiscount(percentageTextField.getText(), fromDatePicker.getValue(), toDatePicker.getValue(), user.employee);
    }
}
