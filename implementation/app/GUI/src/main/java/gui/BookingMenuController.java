package gui;

import businesslogic.BookingManager;
import datarecords.Booking;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.util.function.Supplier;

public class BookingMenuController {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final BookingManager bookingManager;

    @FXML
    private TextField searchTextField;

    public void searchBooking() {
        String searchBooking = searchTextField.getText().toLowerCase();
        ObservableList<Booking> filteredList = FXCollections.observableArrayList();
    }

    public void switchToEditBookingScene(ActionEvent actionEvent) {
    }

    public void deleteBookingInMenu(ActionEvent actionEvent) {
    }

    public void toCreateBooking() {
        sceneManagerSupplier.get().changeScene("createBookingView");
    }

    public void backToMenu() {
        sceneManagerSupplier.get().changeScene("customerView");
    }

    public BookingMenuController(Supplier<SceneManager> sceneManagerSupplier, BookingManager bookingManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.bookingManager = bookingManager;
    }
}
