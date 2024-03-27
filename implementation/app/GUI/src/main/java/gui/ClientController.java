package gui;

import businesslogic.ClientManager;
import datarecords.Client;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * FXML Client Controller class.
 * The controller class contains GUI-logic (no business logic!). It reacts on
 * GUI events like button clicks. It triggers the BusinessLogic layer
 * to do the real work. Furthermore the controller will trigger navigation
 * and update the GUI.
 *
 * @author Informatics Fontys Venlo
 */
class ClientController implements Initializable {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final ClientManager clientManager;
    @FXML
    private TextField firstName;
    @FXML
    private TextField lastName;
    @FXML
    private TextField dob;
    @FXML
    private Button saveButton;
    @FXML
    private Button toSecondaryButton;
    @FXML
    private Label result;

    public ClientController(Supplier<SceneManager> sceneManagerSupplier, ClientManager clientManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.clientManager = clientManager;
    }

    @FXML
    private void toSecondary() {
        Consumer<EmpManagerMenuController> consumer
                = (c) -> c.setPreviousView("Client");
        sceneManagerSupplier.get().changeScene("empManagerMenu", consumer);
    }

    @FXML
    private void storeClient() {

        Client client = new Client(firstName.getText(), lastName.getText(), LocalDate.parse(dob.getText()));

        Client clientAdded = clientManager.add(client);

        result.setText("Client added: " + clientAdded.toString());
    }

 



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
