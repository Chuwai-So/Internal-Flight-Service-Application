package gui;

import businesslogic.BookingManager;
import datarecords.Booking;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.function.Supplier;

public class BookingMenuController {
    private Booking selectedBooking;
    @FXML
    private TableView<Booking> bookingTableView;

    @FXML
    private Button createBookingButton;

    @FXML
    private Button deleteBookingButton;

    @FXML
    private Button editBookingButton;

    @FXML
    private Button searchButton;

    @FXML
    private TextField searchTextField;

    @FXML
    private Button secondaryButton;

    @FXML
    private TableColumn<Booking, String> tableColumnBookingId;

    @FXML
    private TableColumn<Booking, String> tableColumnCustomerFirstName;

    @FXML
    private TableColumn<Booking, String> tableColumnCustomerLastName;

    @FXML
    private TableColumn<Booking, String> tableColumnEmployeeName;

    @FXML
    private TableColumn<Booking, String> tableColumnPrice;


    @FXML
    void toPrevious(ActionEvent event) {

    }

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final BookingManager bookingManager;

    ObservableList<Booking> bookingsObservableList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        tableColumnBookingId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tableColumnCustomerFirstName.setCellValueFactory(new PropertyValueFactory<>("customerFirstname"));
        tableColumnCustomerLastName.setCellValueFactory(new PropertyValueFactory<>("customerLastname"));
        tableColumnPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        tableColumnEmployeeName.setCellValueFactory(new PropertyValueFactory<>("employeeId"));

        bookingsObservableList.addAll(bookingManager.getAll());
        //bookingsObservableList.sort(Comparator.comparing(Booking::getId));
        bookingTableView.setItems(bookingsObservableList);

        setupBookingSelectionOnClick();
        bookingTableView.refresh();

    }

    private void setupBookingSelectionOnClick() {
        bookingManager.setSelectedBooking(null);
        selectedBooking = null;
        bookingTableView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                TablePosition position = bookingTableView.getSelectionModel().getSelectedCells().get(0);
                int row = position.getRow();
                selectedBooking = bookingTableView.getItems().get(row);
                bookingManager.setSelectedBooking(selectedBooking);
                // System.out.println("Booking selected: " + selectedBooking.() + " " + selectedBooking.() + " ID: " + bookingManager.getSelectedBooking().getId());
            }
        });
    }

    @FXML
    public void searchBooking() {
        String searchBooking = searchTextField.getText().toLowerCase();
        ObservableList<Booking> filteredList = FXCollections.observableArrayList();
        for (Booking booking : bookingsObservableList) {
            if (searchBooking.equals("")) {
                bookingTableView.setItems(bookingsObservableList);
                return;
            }
            if (searchBooking.equals(booking.id + "") || (booking.getFullCustomerName()).toLowerCase().contains(searchBooking)) {
                filteredList.add(booking);
            }
        }
        bookingTableView.setItems(filteredList);
    }

    public void switchToEditBookingScene() {
        sceneManagerSupplier.get().changeScene("editBooking");
    }

    public void deleteBookingInMenu() {
        bookingManager.delete(selectedBooking.id);
        bookingsObservableList.remove(selectedBooking);
        bookingTableView.refresh();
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

