package gui;
import businesslogic.*;
import datarecords.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import javafx.scene.text.Text;
import org.controlsfx.control.tableview2.filter.filtereditor.SouthFilter;
import org.controlsfx.control.textfield.TextFields;
import persistence.PersistenceDatabaseException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
public class CustomerController{
    private final Supplier<SceneManager> sceneManagerSupplier;

    private final ClientManager clientManager;

    private Client selectedCustomer;

    @FXML private Button secondaryButton;
    @FXML
    private TableView<Client> customerTableView;
    @FXML
    private TextField searchTextField;
    @FXML
    private Button searchButton;
    @FXML
    private VBox customerVBox;
    @FXML
    ObservableList<Client> customerObservableist = FXCollections.observableArrayList();
    @FXML
    private TableColumn<Client, Integer> customerColumnID;
    @FXML
    private TableColumn<Client, String> customerColumnFirstName;
    @FXML
    private TableColumn<Client, String> customerColumnLastName;
    @FXML
    private TableColumn<Client, LocalDate> customerColumnBirthdate;
    @FXML
    private Button editCustomerBtn;
    @FXML
    private Button deleteCustomerBtn;
    @FXML
    private Button createCustomerBtn;

    @FXML
    private Pane eAndCPane;
    @FXML
    private TextField customerFirstName;
    @FXML
    private TextField customerLastName;
    @FXML
    private DatePicker customerBirthDate;
    @FXML
    private Button saveCustomerBtn;
    @FXML
    private Button saveCustomerEditBtn;
    @FXML
    private Label firstNameErrMsg;
    @FXML
    private Label lastNameErrMsg;
    @FXML
    private Label birthdateErrMsg;
    @FXML
    private Label successMsg;
    @FXML
    private Label exceptionErrMsg;



    public CustomerController(Supplier<SceneManager> sceneManagerSupplier, ClientManager clientManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.clientManager = clientManager;
    }

    private void setupCustomerSelectOnClick() {
        customerTableView.setOnMouseClicked(e -> {
            TablePosition position = customerTableView.getSelectionModel().getSelectedCells().get(0);
            int row = position.getRow();
            selectedCustomer = customerTableView.getItems().get(row);
            System.out.println("Customer selected " + selectedCustomer.getId());
           editCustomerBtn.setDisable(false);
        });
    }

    @FXML
    private void setCustomerTableView() {
        customerObservableist.sort(Comparator.comparing(Client::getId));
        customerColumnID.setCellValueFactory(new PropertyValueFactory<>("id"));
        customerColumnFirstName.setCellValueFactory(new PropertyValueFactory<>("firstname"));
        customerColumnLastName.setCellValueFactory(new PropertyValueFactory<>("lastname"));
        customerColumnBirthdate.setCellValueFactory(new PropertyValueFactory<>("birthdate"));
        customerTableView.setItems(customerObservableist);
        setupCustomerSelectOnClick();
    }

    @FXML
    private void customerDefault() {
        try {
            System.out.println("In customer pane");
            customerObservableist.clear();
            clientManager.refresh();
            customerObservableist.addAll(clientManager.getAllClient());
            setCustomerTableView();
            editCustomerBtn.setDisable(true);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void initialize() {
        customerDefault();
    }

    public void backToMenu() {
        sceneManagerSupplier.get().changeScene("home");
    }

    @FXML
    private void handleCustomerSearchBtn() {
        if (!searchTextField.getText().isBlank()) {
            customerObservableist.clear();
            try {
                customerObservableist.addAll(clientManager.getByName(searchTextField.getText()));
                setCustomerTableView();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            customerDefault();
        }
    }

    @FXML
    private void handleCreateCustomerButton() {
        customerVBox.setVisible(false);
        eAndCPane.setVisible(true);
        saveCustomerEditBtn.setVisible(false);
        saveCustomerBtn.setVisible(true);
        handleCustomerReset();
    }

    @FXML
    private void handleEditCustomerBtn() {
        customerVBox.setVisible(false);
        eAndCPane.setVisible(true);
        customerFirstName.setText(selectedCustomer.firstname);
        customerLastName.setText(selectedCustomer.lastname);
        customerBirthDate.setValue(selectedCustomer.birthdate);
        saveCustomerBtn.setVisible(false);
        saveCustomerEditBtn.setVisible(true);
    }

    @FXML
    private void handleDeleteCustomerBtn() {
        clientManager.deleteById(selectedCustomer);
        customerDefault();
    }

    @FXML
    private void handleCustomerSaveBtn() {
        firstNameErrMsg.setVisible(false);
        lastNameErrMsg.setVisible(false);
        birthdateErrMsg.setVisible(false);
        boolean isValid = true;
        if (customerFirstName.getText().isEmpty()) {
            firstNameErrMsg.setVisible(true);
            isValid = false;
        }
        if (customerLastName.getText().isEmpty()) {
            lastNameErrMsg.setVisible(true);
            isValid = false;
        }
        if (customerBirthDate.getValue() == null) {
            birthdateErrMsg.setVisible(true);
            isValid = false;
        }
        if (isValid) {
            String firstname = customerFirstName.getText();
            String lastname = customerLastName.getText();
            LocalDate birthdate = customerBirthDate.getValue();
            Client newClient = new Client(firstname, lastname, birthdate);
            try {
                clientManager.insert(newClient);
                showSuccessMsg("Customer Created successfully!");
                handleCustomerReset();
            } catch (IllegalArgumentException | PersistenceDatabaseException e) {
                showExceptionErrorMsg(e.getMessage());

            }
        }
    }

    @FXML
    private void handleSaveEditCustomerBtn() {
        int id = selectedCustomer.id;
        firstNameErrMsg.setVisible(false);
        lastNameErrMsg.setVisible(false);
        birthdateErrMsg.setVisible(false);
        boolean isValid = true;
        if (customerFirstName.getText().isEmpty()) {
            firstNameErrMsg.setVisible(true);
            isValid = false;
        }
        if (customerLastName.getText().isEmpty()) {
            lastNameErrMsg.setVisible(true);
            isValid = false;
        }
        if (customerBirthDate.getValue() == null) {
            birthdateErrMsg.setVisible(true);
            isValid = false;
        }

        if (isValid) {
            String firstname = customerFirstName.getText();
            String lastname = customerLastName.getText();
            LocalDate birthdate = customerBirthDate.getValue();
            Client newClient = new Client(id, firstname, lastname, birthdate);
            try {
                clientManager.updateById(newClient);
                showSuccessMsg("Passenger edited successfully!");
                handleCustomerReset();
            } catch (IllegalArgumentException | PersistenceDatabaseException e) {
               showExceptionErrorMsg(e.getMessage());
            }
        }

        System.out.println("edit saved!");
    }
    @FXML
    private void showSuccessMsg(String message) {
        successMsg.setText(message);
        successMsg.setVisible(true);
        Timeline timeline = new Timeline();
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(2), e -> successMsg.setVisible(false)));
        timeline.setCycleCount(1);
        timeline.play();
    }

    @FXML
    private void showExceptionErrorMsg(String message) {
        exceptionErrMsg.setText(message);
        exceptionErrMsg.setVisible(true);
        Timeline timeline = new Timeline();
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(2), e -> exceptionErrMsg.setVisible(false)));
        timeline.setCycleCount(1);
        timeline.play();
    }

    @FXML
    private void handleCustomerReset() {
        customerFirstName.clear();
        customerLastName.clear();
        customerBirthDate.setValue(null);
    }

    @FXML
    private void handleBackToList() {
        eAndCPane.setVisible(false);
        customerVBox.setVisible(true);
        customerDefault();
    }








}
