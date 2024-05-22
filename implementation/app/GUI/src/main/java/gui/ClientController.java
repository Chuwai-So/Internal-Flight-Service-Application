package gui;

import businesslogic.BusinessLogic;
import businesslogic.ClientManager;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.Consumer;
import java.util.function.Supplier;

class ClientController implements Initializable {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final BusinessLogic businessLogic;
    @FXML
    private TextField firstName;
    @FXML
    private TextField lastName;
    @FXML
    private TextField dob;
    @FXML
    private Button toManagementDashboardButton;
    @FXML
    private Button toSecondaryButton;
    @FXML
    private Label result;

    public ClientController(Supplier<SceneManager> sceneManagerSupplier, BusinessLogic businessLogic) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.businessLogic = businessLogic;
    }

    @FXML
    private void toEmployeeManagerMenu() {
        Consumer<EmployeeManagerMenuController> consumer
                = (c) -> c.setPreviousView("Client");
        sceneManagerSupplier.get().changeScene("employeeManagerMenu", consumer);
    }


    @FXML
    private void toCreateBooking() {
        sceneManagerSupplier.get().changeScene("createBookingView");
    }

    @FXML
    private void switchToLogin() {
        sceneManagerSupplier.get().changeScene("loginView");
        businessLogic.getAuthenticationManager().logout();
    }

    @FXML
    private void switchToDashboard() {
        sceneManagerSupplier.get().changeScene("Dashboard");
    }

    @FXML
    private void toFinanceMenu() {
        sceneManagerSupplier.get().changeScene("financeMenu");
    }

//    @FXML
//    private void storeClient() {
//
//        Client client = new Client(firstName.getText(), lastName.getText(), LocalDate.parse(dob.getText()));
//
//        Client clientAdded = clientManager.add(client);
//
//        result.setText("Client added: " + clientAdded.toString());
//    }


    /**
     * Initializes the controller class.
     *
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }

}
