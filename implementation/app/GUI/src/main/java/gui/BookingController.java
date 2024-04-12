package gui;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class BookingController implements Initializable {


    @FXML
    private Button AddCustomerToBookingButton;

    @FXML
    private Button AddPassangerToBookingButton;

    @FXML
    private TextField AmountMeat;

    @FXML
    private TextField AmountVegan;

    @FXML
    private TextField AmountVegetarian;

    @FXML
    private Button BackToTripSelectButton;

    @FXML
    private CheckBox BusinessClassCheckBox;

    @FXML
    private CheckBox LegSpaceCheckBox;

    @FXML
    private CheckBox LuggageSpaceCheckBox;

    @FXML
    private CheckBox MeatMealCheckBox;

    @FXML
    private Label NoNumberMeatMealError;

    @FXML
    private Label NoNumberVeganMealError;

    @FXML
    private Label NoNumberVegetarianMealError;

    @FXML
    private Button SaveBookingButton;

    @FXML
    private CheckBox VeganMealCheckBox;

    @FXML
    private CheckBox VegetarianMealCheckBox;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}


