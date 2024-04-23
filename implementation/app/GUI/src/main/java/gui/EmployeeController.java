package gui;

import businesslogic.EmployeeManager;
import datarecords.Employee;
import datarecords.EmployeeRole;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class EmployeeController implements Initializable {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final EmployeeManager employeeManager;

    @FXML
    private TextField inputFirstName;
    @FXML
    private TextField inputLastName;
    @FXML
    private TextField inputPassword;

    @FXML
    private TextField inputNewFirstName = new TextField();
    @FXML
    private TextField inputNewLastName = new TextField();
    @FXML
    private TextField inputNewPassword = new TextField();

    @FXML
    private CheckBox inputCheckBoxRoleAgent = new CheckBox();
    @FXML
    private CheckBox inputCheckBoxRoleSales = new CheckBox();
    @FXML
    private CheckBox inputCheckBoxRoleManager = new CheckBox();
    @FXML
    private CheckBox inputCheckBoxRoleAdmin = new CheckBox();

    @FXML
    private CheckBox inputCheckBoxNewRoleAgent = new CheckBox();
    @FXML
    private CheckBox inputCheckBoxNewRoleSales = new CheckBox();
    @FXML
    private CheckBox inputCheckBoxNewRoleManager = new CheckBox();
    @FXML
    private CheckBox inputCheckBoxNewRoleAdmin = new CheckBox();

    private Employee selectedEmployee;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (selectedEmployee != null) {
            displaySelectedEmployee();
        }
    }

    public EmployeeController(Supplier<SceneManager> sceneManagerSupplier, EmployeeManager employeeManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.employeeManager = employeeManager;
        this.selectedEmployee = employeeManager.getSelectedEmployee();
    }

    @FXML
    private void storeEmployee() {
        Employee emp = new Employee(inputFirstName.getText(), inputLastName.getText(), getRoles(), inputPassword.getText());
        employeeManager.insert(emp);
        toSecondary();
    }

    @FXML
    private void editSelectedEmployee() {
        Employee emp = new Employee(selectedEmployee.getId() ,inputNewFirstName.getText(), inputNewLastName.getText(), getNewRoles(), inputNewPassword.getText() );
        employeeManager.update(emp);
        toSecondary();
    }

    @FXML
    private void toSecondary() {
        Consumer<EmployeeManagerMenuController> consumer
                = (c) -> c.setPreviousView("Client");
        sceneManagerSupplier.get().changeScene("employeeManagerMenu", consumer);
    }


    private List<EmployeeRole> getRoles() {
        List<EmployeeRole> list = new ArrayList<>();
        if (inputCheckBoxRoleAgent.isSelected()) {
            list.add(EmployeeRole.AGENT);
        }
        if (inputCheckBoxRoleSales.isSelected()) {
            list.add(EmployeeRole.SALES);
        }
        if (inputCheckBoxRoleManager.isSelected()) {
            list.add(EmployeeRole.MANAGER);
        }
        if (inputCheckBoxRoleAdmin.isSelected()) {
            list.add(EmployeeRole.ADMIN);
        }
        return list;
    }

    private List<EmployeeRole> getNewRoles() {
        List<EmployeeRole> list = new ArrayList<>();
        if (inputCheckBoxNewRoleAgent.isSelected()) {
            list.add(EmployeeRole.AGENT);
        }
        if (inputCheckBoxNewRoleSales.isSelected()) {
            list.add(EmployeeRole.SALES);
        }
        if (inputCheckBoxNewRoleManager.isSelected()) {
            list.add(EmployeeRole.MANAGER);
        }
        if (inputCheckBoxNewRoleAdmin.isSelected()) {
            list.add(EmployeeRole.ADMIN);
        }
        return list;
    }

    public void displaySelectedEmployee() {
        this.inputNewFirstName.setText(selectedEmployee.getFirstname());
        this.inputNewLastName.setText(selectedEmployee.getLastname());
        this.inputNewPassword.setText(selectedEmployee.getPassword());

        if (selectedEmployee.getRoles().contains(EmployeeRole.ADMIN)) {
            inputCheckBoxNewRoleAdmin.setSelected(true);
        }
        if (selectedEmployee.getRoles().contains(EmployeeRole.SALES)) {
            inputCheckBoxNewRoleSales.setSelected(true);
        }
        if (selectedEmployee.getRoles().contains(EmployeeRole.AGENT)) {
            inputCheckBoxNewRoleAgent.setSelected(true);
        }
        if (selectedEmployee.getRoles().contains(EmployeeRole.MANAGER)) {
            inputCheckBoxNewRoleManager.setSelected(true);
        }
    }

    @FXML
    private void resetCreateAccountFields() {
        inputFirstName.clear();
        inputLastName.clear();
        inputPassword.clear();
        inputCheckBoxRoleAgent.setSelected(false);
        inputCheckBoxRoleSales.setSelected(false);
        inputCheckBoxRoleManager.setSelected(false);
        inputCheckBoxRoleAdmin.setSelected(false);
    }

    @FXML
    private void resetEditAccountFields() {
        inputNewFirstName.setText(selectedEmployee.getFirstname());
        inputNewLastName.setText(selectedEmployee.getLastname());
        inputNewPassword.setText(selectedEmployee.password);

        inputCheckBoxNewRoleAgent.setSelected(false);
        inputCheckBoxNewRoleSales.setSelected(false);
        inputCheckBoxNewRoleManager.setSelected(false);
        inputCheckBoxNewRoleAdmin.setSelected(false);

        if (selectedEmployee.getRoles().contains(EmployeeRole.ADMIN)){
            inputCheckBoxNewRoleAdmin.setSelected(true);
        } else if (selectedEmployee.getRoles().contains(EmployeeRole.MANAGER)) {
            inputCheckBoxNewRoleManager.setSelected(true);
        } else if (selectedEmployee.getRoles().contains(EmployeeRole.SALES)) {
            inputCheckBoxNewRoleSales.setSelected(true);
        } else if (selectedEmployee.getRoles().contains(EmployeeRole.AGENT)){
            inputCheckBoxNewRoleAgent.setSelected(true);
        }

    }

}
