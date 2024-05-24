package gui;

import businesslogic.AuthenticationManager;
import businesslogic.BusinessLogic;
import businesslogic.EmployeeNotFoundException;
import datarecords.DiscountTimed;
import datarecords.DiscountTimedTimeframe;
import datarecords.Employee;
import datarecords.User;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.util.function.Supplier;

public class FinanceMenuController {
    private final Supplier<SceneManager> sceneManagerSupplier;
    BusinessLogic businessLogic;
    AuthenticationManager authenticationManager;
    @FXML
    private TextField earlyBirdPercent;
    @FXML
    private TextField earlyBirdMin;
    @FXML
    private TextField lastMinutePercent;
    @FXML
    private TextField lastMinuteMin;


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
