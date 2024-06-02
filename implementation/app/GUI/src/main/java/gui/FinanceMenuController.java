package gui;

import businesslogic.*;
import datarecords.DiscountTimed;
import datarecords.User;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;
import java.util.function.Supplier;

public class FinanceMenuController {
    private final Supplier<SceneManager> sceneManagerSupplier;
    BusinessLogic businessLogic;
    AuthenticationManager authenticationManager;

    FinanceManager financeManager;

    @FXML
    private TextField bcPercentField;

    @FXML
    private TableView<?> discountTableView;

    @FXML
    private TextField earlyBirdMin;

    @FXML
    private TextField earlyBirdPercent;

    @FXML
    private TextField ecPriceField;

    @FXML
    private TextField lastMinuteMin;

    @FXML
    private TextField lastMinutePercent;

    @FXML
    private Label errorLabel;
    @FXML
    private Label discountErrorLabel;

    @FXML
    private Button saveGlobalDiscount;

    @FXML
    private Button savePPK;

    @FXML
    private Button secondaryButton;

    @FXML
    private TableColumn<?, ?> tableColumnFirstName;

    @FXML
    private TableColumn<?, ?> tableColumnID;

    @FXML
    private TableColumn<?, ?> tableColumnID1;

    @FXML
    private TableColumn<?, ?> tableColumnLastName;

    @FXML
    private TableColumn<?, ?> tableColumnRoles;

    public FinanceMenuController(Supplier<SceneManager> sceneManagerSupplier, BusinessLogic businessLogic) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.businessLogic = businessLogic;
        this.authenticationManager = new AuthenticationManager(businessLogic);
        this.financeManager = new FinanceManager(businessLogic);
    }

    @FXML
    private void switchToPrimary() {
        sceneManagerSupplier.get().changeScene("home");
    }

    @FXML
    private void switchToGlobalDiscountCreator() {
        sceneManagerSupplier.get().changeScene("GlobalDiscountCreator");
    }

    @FXML
    private void editTimedDiscounts() {
        discountErrorLabel.setStyle("-fx-text-fill: red;");
        User user = authenticationManager.user();
        if (earlyBirdPercent.getText().isEmpty() || earlyBirdMin.getText().isEmpty() || lastMinutePercent.getText().isEmpty() || lastMinuteMin.getText().isEmpty()) {
            discountErrorLabel.setText("Please fill out all the fields!");
            return;
        }
        try {
            financeManager.insertTimedDiscounts(earlyBirdPercent.getText(), earlyBirdMin.getText(), lastMinutePercent.getText(), lastMinuteMin.getText(), user.employee);
            discountErrorLabel.setStyle("-fx-text-fill: green;");
            discountErrorLabel.setText("saved!");
        } catch (NumberFormatException e) {
            discountErrorLabel.setText("Please only insert numbers");
        } catch (NegativeNumberException e) {
            discountErrorLabel.setText(e.getMessage());
        } catch (NumberToHighException e) {
            discountErrorLabel.setText(e.getMessage());
        }
    }

    @FXML
    public void initialize() {
        List<DiscountTimed> currentDiscounts = financeManager.getCurrentDiscounts();
        if (currentDiscounts.isEmpty()) {
            earlyBirdPercent.clear();
            earlyBirdMin.clear();
            lastMinutePercent.clear();
            lastMinuteMin.clear();
        } else {
            earlyBirdPercent.setText("" + currentDiscounts.get(0).percentage);
            earlyBirdMin.setText("" + currentDiscounts.get(0).delta);
            lastMinutePercent.setText("" + currentDiscounts.get(1).percentage);
            lastMinuteMin.setText("" + currentDiscounts.get(1).delta);
        }

        // errorLabel.setVisible(false);
        // List<Double> ppk =  financeManager.getLatestPPK();
        // if (ppk.isEmpty()){
        //     ecPriceField.clear();
        //     bcPercentField.clear();
        // } else {
        //     ecPriceField.setText(String.valueOf(ppk.get(0)));
        //     bcPercentField.setText(String.valueOf(ppk.get(1)));
        // }

    }

    @FXML
    private void handlePriceSettingsSave() {

        // if (isValidDouble(ecPriceField.getText()) && isValidDouble(bcPercentField.getText())) {
        //     errorLabel.setText("Price has been set!");
        //     errorLabel.setStyle("-fx-text-fill: green;");
        //     errorLabel.setVisible(true);
        //     financeManager.insertPPK(
        //             Double.valueOf(ecPriceField.getText()),
        //             Double.valueOf(bcPercentField.getText()),
        //             1);

        //     System.out.println(ecPriceField.getText());
        //     System.out.println(bcPercentField.getText());

        // } else {
        //     errorLabel.setText("Invalid value! Format: Double");
        //     errorLabel.setStyle("-fx-text-fill: red;");
        //     errorLabel.setVisible(true);

        // }
    }

    ;


    private boolean isValidDouble(String text) {

        try {
            Double.parseDouble(text);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
