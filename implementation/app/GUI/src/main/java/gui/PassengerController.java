package gui;

import businesslogic.ClientManager;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.Supplier;

public class PassengerController  {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final ClientManager passengerManager;

    @FXML
    private TextField inputFirstName;
    @FXML
    private TextField inputLastName;

    @FXML
    private DatePicker dateDatePicker;

    public PassengerController(Supplier<SceneManager> sceneManagerSupplier, ClientManager passengerManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.passengerManager = passengerManager;
    }

    public void setPreviousView(String name) {

    }

    private void toSecondary() {
        sceneManagerSupplier.get().changeScene("createBookingView");  // Ensure "createBooking" is the correct scene name
    }
}
