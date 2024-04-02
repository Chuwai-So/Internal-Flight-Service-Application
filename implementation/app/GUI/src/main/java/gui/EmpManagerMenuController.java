package gui;

import businesslogic.EmployeeManager;
import datarecords.Employee;
import datarecords.EmployeeRole;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.function.Supplier;

class EmpManagerMenuController {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final EmployeeManager employeeManager;
    @FXML
    private Button secondaryButton;
    @FXML
    private Button createAccountButton;
    @FXML
    private Button toEmployeeManagementMenuButton;
    @FXML
    private Label prevLabel;
    @FXML
    private TextField searchTextField;
    @FXML
    private Button searchButton;
    @FXML
    private TableView<Employee> employeeTableView;

    @FXML private TableColumn<Employee, String> tableColumnID;
    @FXML private TableColumn<Employee, String> tableColumnFirstName;
    @FXML private TableColumn<Employee, String> tableColumnLastName;
    @FXML private TableColumn<Employee, String> tableColumnRoles;

    public static ArrayList<Employee> listDummy = new ArrayList<>();
    ObservableList<Employee> employeesObservableList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        tableColumnID.setCellValueFactory(new PropertyValueFactory<>("id"));
        tableColumnFirstName.setCellValueFactory(new PropertyValueFactory<>("firstname"));
        tableColumnLastName.setCellValueFactory(new PropertyValueFactory<>("lastname"));
        tableColumnRoles.setCellValueFactory(new PropertyValueFactory<>("roles"));

        listDummy.add(new Employee(1, "Jan", "Afwfw", List.of(EmployeeRole.SALES)));
        listDummy.add(new Employee(2, "Felix", "Bfgrr", List.of(EmployeeRole.SALES)));
        listDummy.add(new Employee(3, "Louis", "Cgegs", List.of(EmployeeRole.SALES)));

        employeesObservableList.addAll(employeeManager.findAll());
        employeeTableView.setItems(employeesObservableList);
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

    @FXML
    private void searchEmp() {
        employeeTableView.getItems().clear();
        for (Employee e : listDummy) {
            if (e.getFirstname().contains(searchTextField.getText())) {
                employeeTableView.getItems().add(e);
            }
        }
    }

    public void setPreviousView(String view) {
        //prevLabel.setText(view);
    }

    public EmpManagerMenuController(Supplier<SceneManager> sceneManagerSupplier, EmployeeManager employeeManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.employeeManager = employeeManager;
    }
}