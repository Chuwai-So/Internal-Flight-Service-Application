package gui;

import businesslogic.BookingManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.util.function.Supplier;

public class BookingEditController {
    private final Supplier<SceneManager> sceneManagerSupplier;
    private final BookingManager bookingManager;

    @FXML
    private TextField customerFirstname;

    @FXML
    private TextField customerLastname;

    @FXML
    private TextField discount;

    @FXML
    private TextField employeeFirstname;

    @FXML
    private TextField employeeLastname;

    @FXML
    private TextField price;

    @FXML
    private Button backToMenuButton;

    @FXML
    private Button resetButton;

    @FXML
    private Button saveButton;


    public BookingEditController(Supplier<SceneManager> sceneManagerSupplier, BookingManager bookingManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.bookingManager = bookingManager;
    }

    @FXML
    public void initialize() {


        //   employeeFirstname.setText(initialEmployeeFirstname);
        //   employeeLastname.setText(initialEmployeeLastname);
        //   customerFirstname.setText(initialCustomerFirstname);
        //   customerLastname.setText(initialCustomerLastname);
        //   discount.setText(initialDiscount);
        //   price.setText(initialPrice);
//
        //   bookingsObservableList.addAll(bookingManager.getAll());
        //   //bookingsObservableList.sort(Comparator.comparing(Booking::getId));
        //   bookingTableView.setItems(bookingsObservableList);
//
        //   setupBookingSelectionOnClick();
        //   bookingTableView.refresh();

    }

    @FXML
    void backToMenu(ActionEvent event) {

    }

    @FXML
    void editBooking(ActionEvent event) {

    }

    @FXML
    void resetEditBookingFields(ActionEvent event) {

    }

}
