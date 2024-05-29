package gui;

import datarecords.Booking;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class BookingManagerMenuController {

    @FXML
    private TextField searchTextField;

    public void searchBooking() {
        String searchBooking = searchTextField.getText().toLowerCase();
        ObservableList<Booking> filteredList = FXCollections.observableArrayList();
    }

}
