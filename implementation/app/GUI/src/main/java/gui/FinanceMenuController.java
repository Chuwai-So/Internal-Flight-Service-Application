package gui;

import businesslogic.AuthenticationManager;
import businesslogic.BusinessLogic;
import businesslogic.EmployeeNotFoundException;
import businesslogic.FinanceManager;
import datarecords.Employee;
import datarecords.User;
import javafx.fxml.FXML;
import javafx.scene.control.*;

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
        sceneManagerSupplier.get().changeScene("customerView");
    }

    @FXML
    private void editTimedDiscounts() {
        User user = authenticationManager.user();
        try {

            Employee employee = businessLogic.getEmployeeManager().getSpecific(user.employee); // might thorw an exception
            if (earlyBirdPercent.getText().isEmpty() || earlyBirdMin.getText().isEmpty() || lastMinutePercent.getText().isEmpty() || lastMinuteMin.getText().isEmpty()) {
                System.out.println("Pls fill in all the numbers");
                return;
            }
            //DiscountTimed earlyBird = new DiscountTimed(Double.valueOf(earlyBirdPercent.getText()), Double.valueOf(earlyBirdMin.getText()), DiscountTimedTimeframe.BEFORE, employee);
            //DiscountTimed lastMinute = new DiscountTimed(Double.valueOf(lastMinutePercent.getText()), Double.valueOf(lastMinuteMin.getText()), DiscountTimedTimeframe.AFTER, employee);
            financeManager.insertTimedDiscounts(earlyBirdPercent.getText(), earlyBirdMin.getText(), lastMinutePercent.getText(), lastMinuteMin.getText(), employee);

        } catch (EmployeeNotFoundException e) {
            System.out.println("Could not find the employee.");
        } catch (NumberFormatException e) {
            System.out.println("Please insert valid data!");
        }
    }

    @FXML
    public void initialize() {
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
