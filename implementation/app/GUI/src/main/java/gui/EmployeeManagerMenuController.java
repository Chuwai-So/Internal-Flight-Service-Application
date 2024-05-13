package gui;

import businesslogic.EmployeeManager;
import businesslogic.EmployeeNotFoundException;
import datarecords.Employee;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Comparator;
import java.util.function.Supplier;

class EmployeeManagerMenuController {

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
    private Button editAccountButton;
    @FXML
    private Button deleteAccountButton;
    @FXML
    private TableView<Employee> employeeTableView;

    private Employee selectedEmployee;


    @FXML
    private TableColumn<Employee, String> tableColumnID;
    @FXML
    private TableColumn<Employee, String> tableColumnFirstName;
    @FXML
    private TableColumn<Employee, String> tableColumnLastName;
    @FXML
    private TableColumn<Employee, String> tableColumnRoles;
    ObservableList<Employee> employeesObservableList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        tableColumnID.setCellValueFactory(new PropertyValueFactory<>("id"));
        tableColumnFirstName.setCellValueFactory(new PropertyValueFactory<>("firstname"));
        tableColumnLastName.setCellValueFactory(new PropertyValueFactory<>("lastname"));
        tableColumnRoles.setCellValueFactory(new PropertyValueFactory<>("roles"));

        employeesObservableList.addAll(employeeManager.getAll());
        employeesObservableList.sort(Comparator.comparing(Employee::getId));
        employeeTableView.setItems(employeesObservableList);

        setupEmployeeSelectionOnClick();
        employeeTableView.refresh();

    }

    @FXML
    private void switchToPrimary() {
        sceneManagerSupplier.get().changeScene("customerView");
    }

    @FXML
    private void switchToEmpManagerMenu() {
        sceneManagerSupplier.get().changeScene("employeeManagerMenu");
    }

    @FXML
    private void switchToCreateAccount() {
        selectedEmployee = null;
        System.out.println(selectedEmployee);
        sceneManagerSupplier.get().changeScene("createAccount");
    }

    @FXML
    private void switchToEditAccountScene() {
        Employee emp = employeeManager.getSelectedEmployee();
        if (!(emp == null)) {
            sceneManagerSupplier.get().changeScene("editAccount");
        }
    }

    private void setupEmployeeSelectionOnClick() {
        employeeManager.setSelectedEmployee(null);
        selectedEmployee = null;
        employeeTableView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                TablePosition position = employeeTableView.getSelectionModel().getSelectedCells().get(0);
                int row = position.getRow();
                selectedEmployee = employeeTableView.getItems().get(row);
                employeeManager.setSelectedEmployee(selectedEmployee);
                System.out.println("Employee selected: " + selectedEmployee.getFirstname() + " " + selectedEmployee.getLastname() + " ID: " + employeeManager.getSelectedEmployee().getId());
            }
        });
    }

    @FXML
    private void deleteEmployeeInMenu() {
        int id = employeeManager.getSelectedEmployee().getId();
        employeeManager.delete(id);
        employeesObservableList.remove(selectedEmployee);
        employeeTableView.refresh();
    }


    @FXML
    private void searchEmp() {
        String searchText = searchTextField.getText().toLowerCase();
        ObservableList<Employee> filteredList = FXCollections.observableArrayList();

        for (Employee e : employeesObservableList) {
            if (e.getFirstname().toLowerCase().contains(searchText) || e.getLastname().toLowerCase().contains(searchText)) {
                filteredList.add(e);
            }
        }
        employeeTableView.setItems(filteredList);
    }

    public void setPreviousView(String view) {
        //prevLabel.setText(view);
    }

    public EmployeeManagerMenuController(Supplier<SceneManager> sceneManagerSupplier, EmployeeManager employeeManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.employeeManager = employeeManager;
    }


}