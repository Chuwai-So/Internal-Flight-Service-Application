package gui;

import businesslogic.EmployeeManager;
import datarecords.Employee;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import persistence.PersistenceDatabaseException;

import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;

public class EmployeeManagerController {
    private final Supplier<SceneManager> sceneManagerSupplier;
    private final EmployeeManager employeeManager;


    ObservableList<Employee> employees = FXCollections.observableArrayList();
    Employee selected = null;
    String search = "";

    @FXML
    private Button buttonEdit;
    @FXML
    private Button buttonDelete;

    @FXML
    private TextField searchTextField;

    @FXML
    private TableView<Employee> tableView;
    @FXML
    private TableColumn<Employee, String> tableColumnID;
    @FXML
    private TableColumn<Employee, String> tableColumnFirstName;
    @FXML
    private TableColumn<Employee, String> tableColumnLastName;
    @FXML
    private TableColumn<Employee, String> tableColumnRoles;

    EmployeeManagerController(Supplier<SceneManager> sceneManagerSupplier, EmployeeManager employeeManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.employeeManager = employeeManager;
    }

    @FXML
    public void initialize() {
        tableColumnID.setCellValueFactory(new PropertyValueFactory<>("id"));
        tableColumnFirstName.setCellValueFactory(new PropertyValueFactory<>("firstname"));
        tableColumnLastName.setCellValueFactory(new PropertyValueFactory<>("lastname"));
        tableColumnRoles.setCellValueFactory(new PropertyValueFactory<>("roles"));

        buttonEdit.setDisable(true);
        buttonDelete.setDisable(true);

        tableView.setOnMouseClicked(event -> {
            selected = tableView.getSelectionModel().getSelectedItem();
            buttonEdit.setDisable(selected == null);
            buttonDelete.setDisable(selected == null);
        });

        refresh();
    }

    public void navigateToHome() {
        sceneManagerSupplier.get().changeScene("home");
    }

    public void navigateToCreate() {
        sceneManagerSupplier.get().changeScene("employeeManagerCreate");
    }

    public void navigateToEdit() {
        employeeManager.selected = selected;
        sceneManagerSupplier.get().changeScene("employeeManagerEdit");
    }

    public void refresh() {
        employees.clear();

        List<Employee> employees_ = employeeManager.employees();
        employees_.sort(Comparator.comparing(Employee::getId));
        employees_.stream().filter(e -> e.firstname.toLowerCase().contains(search.toLowerCase()) || e.lastname.toLowerCase().contains(search.toLowerCase())).forEach(employees::add);

        tableView.setItems(employees);
        tableView.refresh();
    }

    @FXML
    void search() {
        search = searchTextField.getText();
        refresh();
    }

    public void delete() {
        if (selected == null) return;
        try {
            employeeManager.delete(selected.id);
            gui.Notifications.notifyInformation("Employee deleted");
        } catch (PersistenceDatabaseException e) {
            gui.Notifications.notifyError("Error while deleting employee");
            System.out.println(e.getMessage());
        } finally {
            refresh();
        }
    }
}