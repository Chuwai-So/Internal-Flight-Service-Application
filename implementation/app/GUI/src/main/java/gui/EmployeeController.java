package gui;

import businesslogic.ClientManager;
import businesslogic.EmployeeManager;
import datarecords.Employee;
import datarecords.EmployeeRole;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class EmployeeController implements Initializable {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final EmployeeManager employeeManager;

    @FXML private TextField inputFirstName;
    @FXML private TextField inputLastName;
    @FXML private TextField inputRoles;
    @FXML private ChoiceBox<EmployeeRole> inputRoleChoiceBox;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        inputRoleChoiceBox.getItems().addAll(EmployeeRole.values());
    }

    public EmployeeController(Supplier<SceneManager> sceneManagerSupplier, EmployeeManager employeeManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.employeeManager = employeeManager;
    }

    @FXML
    private void storeEmployee() {
        Employee emp = new Employee(inputFirstName.getText(), inputLastName.getText(), List.of(inputRoleChoiceBox.getValue()));
        EmpManagerMenuController.listDummy.clear();
        EmpManagerMenuController.listDummy.add(emp);
    }

    @FXML
    private void toSecondary() {
        Consumer<EmpManagerMenuController> consumer
                = (c) -> c.setPreviousView("Client");
        sceneManagerSupplier.get().changeScene("empManagerMenu", consumer);
    }
}
