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

    @FXML private TextField inputFirstName;
    @FXML private TextField inputLastName;

    @FXML private CheckBox inputCheckBoxRoleAgent;
    @FXML private CheckBox inputCheckBoxRoleSales;
    @FXML private CheckBox inputCheckBoxRoleManager;
    @FXML private CheckBox inputCheckBoxRoleAdmin;

    private Employee EmployeeToChange;
    private Employee selectedEmployee;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        selectedEmployee = employeeManager.getSelectedEmployee();
        System.out.println(selectedEmployee.getFirstname() + " " + selectedEmployee.getLastname());
    }

    public EmployeeController(Supplier<SceneManager> sceneManagerSupplier, EmployeeManager employeeManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.employeeManager = employeeManager;
    }

    @FXML
    private void storeEmployee() {
        Employee emp = new Employee(inputFirstName.getText(), inputLastName.getText(), getRoles());
        employeeManager.insert(emp);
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


}
