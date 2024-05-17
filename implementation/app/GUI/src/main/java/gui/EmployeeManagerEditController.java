package gui;

import businesslogic.EmployeeManager;
import datarecords.Employee;
import datarecords.EmployeeRole;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import persistence.PersistenceDatabaseException;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.function.Supplier;

public class EmployeeManagerEditController implements Initializable {
    private final Supplier<SceneManager> sceneManagerSupplier;
    private final EmployeeManager employeeManager;

    @FXML
    public TextField inputFirstName;
    @FXML
    public TextField inputLastName;
    @FXML
    public TextField inputPassword;

    @FXML
    public CheckBox inputRoleAgent;
    @FXML
    public CheckBox inputRoleSales;
    @FXML
    public CheckBox inputRoleManager;
    @FXML
    public CheckBox inputRoleAdmin;

    EmployeeManagerEditController(Supplier<SceneManager> sceneManagerSupplier, EmployeeManager employeeManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.employeeManager = employeeManager;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (employeeManager.selected == null) {
            sceneManagerSupplier.get().changeScene("employeeManager");
            return;
        }

        reset();
    }

    public void reset() {
        inputFirstName.setText(employeeManager.selected.firstname);
        inputLastName.setText(employeeManager.selected.lastname);
        inputPassword.setText("");

        inputRoleAgent.setSelected(employeeManager.selected.roles.contains(EmployeeRole.AGENT));
        inputRoleSales.setSelected(employeeManager.selected.roles.contains(EmployeeRole.SALES));
        inputRoleManager.setSelected(employeeManager.selected.roles.contains(EmployeeRole.MANAGER));
        inputRoleAdmin.setSelected(employeeManager.selected.roles.contains(EmployeeRole.ADMIN));
    }

    @FXML
    public void save() {
        int id = employeeManager.selected.id;

        String firstName = inputFirstName.getText();
        String lastName = inputLastName.getText();
        String password = inputPassword.getText();

        List<EmployeeRole> roles = new ArrayList<>();
        if (inputRoleAgent.isSelected()) roles.add(EmployeeRole.AGENT);
        if (inputRoleSales.isSelected()) roles.add(EmployeeRole.SALES);
        if (inputRoleManager.isSelected()) roles.add(EmployeeRole.MANAGER);
        if (inputRoleAdmin.isSelected()) roles.add(EmployeeRole.ADMIN);

        Employee employee = new Employee(id, firstName, lastName, roles);

        try {
            employeeManager.update(employee, password);
            employeeManager.selected = null;
            gui.Notifications.notifyInformation("Employee updated");
            sceneManagerSupplier.get().changeScene("employeeManager");
        } catch (PersistenceDatabaseException e) {
            gui.Notifications.notifyError("Error while saving employee");
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            gui.Notifications.notifyWarning(e.getMessage());
        }
    }

    public void navigateToEmployeeManager() {
        sceneManagerSupplier.get().changeScene("employeeManager");
    }
}
