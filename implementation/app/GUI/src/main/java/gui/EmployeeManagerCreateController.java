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

public class EmployeeManagerCreateController implements Initializable {
    private final Supplier<SceneManager> sceneManagerSupplier;
    private final EmployeeManager employeeManager;

    @FXML
    private TextField inputFirstName;
    @FXML
    private TextField inputLastName;
    @FXML
    private TextField inputPassword;

    @FXML
    private CheckBox inputRoleAgent = new CheckBox();
    @FXML
    private CheckBox inputRoleSales = new CheckBox();
    @FXML
    private CheckBox inputRoleManager = new CheckBox();
    @FXML
    private CheckBox inputRoleAdmin = new CheckBox();

    public EmployeeManagerCreateController(Supplier<SceneManager> sceneManagerSupplier, EmployeeManager employeeManager) {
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
        inputFirstName.setText("");
        inputLastName.setText("");
        inputPassword.setText("");

        inputRoleAgent.setSelected(false);
        inputRoleSales.setSelected(false);
        inputRoleManager.setSelected(false);
        inputRoleAdmin.setSelected(false);
    }

    public void insert() {
        String firstName = inputFirstName.getText();
        String lastName = inputLastName.getText();
        String password = inputPassword.getText();

        List<EmployeeRole> roles = new ArrayList<>();
        if (inputRoleAgent.isSelected()) roles.add(EmployeeRole.AGENT);
        if (inputRoleSales.isSelected()) roles.add(EmployeeRole.SALES);
        if (inputRoleManager.isSelected()) roles.add(EmployeeRole.MANAGER);
        if (inputRoleAdmin.isSelected()) roles.add(EmployeeRole.ADMIN);

        Employee employee = new Employee(null, firstName, lastName, roles);

        try {
            employeeManager.insert(employee, password);
            gui.Notifications.notifyInformation("Employee created");
            sceneManagerSupplier.get().changeScene("employeeManager");
        } catch (PersistenceDatabaseException e) {
            gui.Notifications.notifyError("Error while creating employee");
            System.out.println(e.getMessage());
        }
    }

    public void navigateToEmployeeManager() {
        sceneManagerSupplier.get().changeScene("employeeManager");
    }
}
