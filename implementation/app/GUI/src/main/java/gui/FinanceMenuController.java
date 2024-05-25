package gui;

import businesslogic.AuthenticationManager;
import businesslogic.BusinessLogic;
import businesslogic.EmployeeNotFoundException;
import datarecords.DiscountTimed;
import datarecords.DiscountTimedTimeframe;
import datarecords.Employee;
import datarecords.User;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.function.Supplier;

public class FinanceMenuController {
    private final Supplier<SceneManager> sceneManagerSupplier;
    BusinessLogic businessLogic;
    AuthenticationManager authenticationManager;

    @FXML
    private TextField bcPriceField;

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
    }

    @FXML
    private void switchToPrimary() {
        sceneManagerSupplier.get().changeScene("customerView");
    }

    @FXML
    private void editTimedDiscounts() {
        User user = authenticationManager.user();
        try {

            Employee employee = businessLogic.getEmployeeManager().getSpecific(user.employee);
            DiscountTimed earlyBird = new DiscountTimed(Double.valueOf(earlyBirdPercent.getText()), Double.valueOf(earlyBirdMin.getText()), DiscountTimedTimeframe.BEFORE, employee);
            DiscountTimed lastMinute = new DiscountTimed(Double.valueOf(lastMinutePercent.getText()), Double.valueOf(lastMinuteMin.getText()), DiscountTimedTimeframe.AFTER, employee);
            businessLogic

        } catch (EmployeeNotFoundException e) {
            System.out.println("Could not find the employee.");
        } catch (Exception e) {
            System.out.println("Please insert valid data!");
        }
    }
}
