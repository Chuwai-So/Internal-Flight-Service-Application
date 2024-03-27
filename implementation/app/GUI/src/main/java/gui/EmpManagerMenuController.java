package gui;

import datarecords.Employee;
import datarecords.EmployeeRole;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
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
    @FXML
    private ListView<Employee> employeeList;

    ArrayList<Employee> listDummy = new ArrayList<>();

    public EmpManagerMenuController(Supplier<SceneManager> sceneManagerSupplier) {
        this.sceneManagerSupplier = sceneManagerSupplier;
    }

    @FXML
    public void initialize() {
        listDummy.add(new Employee(1, "Jan", "A", List.of(EmployeeRole.SALES)));
        listDummy.add(new Employee(1, "Felix", "A", List.of(EmployeeRole.SALES)));
        listDummy.add(new Employee(1, "Louis", "A", List.of(EmployeeRole.SALES)));
        employeeList.getItems().addAll(listDummy);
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
        sceneManagerSupplier.get().changeScene("createAccount");
    }

    public void setPreviousView(String view) {
        prevLabel.setText(view);
    }
}