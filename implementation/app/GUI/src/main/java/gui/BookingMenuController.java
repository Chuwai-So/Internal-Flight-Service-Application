package gui;

import businesslogic.BookingManager;
import datarecords.Booking;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
    private Label editDeleteErrorLabel;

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


    private final Supplier<SceneManager> sceneManagerSupplier;
    private final BookingManager bookingManager;

    ObservableList<Booking> bookingsObservableList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        editDeleteErrorLabel.setVisible(false);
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
                if (bookingTableView.getSelectionModel().getSelectedCells().isEmpty()) {
                    return;
                }

                TablePosition position = bookingTableView.getSelectionModel().getSelectedCells().getFirst();
                int row = position.getRow();
                selectedBooking = bookingTableView.getItems().get(row);
                bookingManager.setSelectedBooking(selectedBooking);
                editDeleteErrorLabel.setVisible(false);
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
        if (selectedBooking == null) {
            editDeleteErrorLabel.setText("Please select a booking");
            editDeleteErrorLabel.setVisible(true);
        } else {
            sceneManagerSupplier.get().changeScene("editBooking");
        }
    }

    public void deleteBookingInMenu() {

        if (selectedBooking == null) {
            editDeleteErrorLabel.setText("Please select a booking");
            editDeleteErrorLabel.setVisible(true);
        } else {
            boolean deletedBooking = bookingManager.delete(selectedBooking.id);
            if (deletedBooking) {
                gui.Notifications.notifyConfirm("Booking successfully deleted");
                bookingsObservableList.remove(selectedBooking);
                bookingTableView.refresh();
            } else {
                gui.Notifications.notifyError("Something went wrong when deleting. Please try again.");
            }
        }
    }

    public void toCreateBooking() {
        sceneManagerSupplier.get().changeScene("createBookingView");
    }

    public void backToMenu() {
        sceneManagerSupplier.get().changeScene("home");
    }

    public BookingMenuController(Supplier<SceneManager> sceneManagerSupplier, BookingManager bookingManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.bookingManager = bookingManager;
    }
}

