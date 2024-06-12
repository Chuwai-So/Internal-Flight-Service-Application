package gui;

import businesslogic.BookingManager;
import businesslogic.EmployeeNotFoundException;
import datarecords.Booking;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.function.Supplier;

public class BookingEditController {

    @FXML
    private Button backToBookingMenuButton;
    @FXML
    private Label discountErrorLabel;
    @FXML
    private Label employeeErrorLabel;

    @FXML
    private TextField discount;

    @FXML
    private TextField employeeId;

    @FXML
    private TextField employeeName;

    @FXML
    private TextField price;

    @FXML
    private Button resetButton;

    @FXML
    private Button saveButton;
    private final Supplier<SceneManager> sceneManagerSupplier;
    private final BookingManager bookingManager;
    private Booking booking;


    public BookingEditController(Supplier<SceneManager> sceneManagerSupplier, BookingManager bookingManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.bookingManager = bookingManager;
    }

    @FXML
    public void initialize() {
        bookingManager.clear();
        discountErrorLabel.setVisible(false);
        employeeErrorLabel.setVisible(false);
        booking = bookingManager.getSelectedBooking();
        employeeId.setText(booking.employee.id + "");
        employeeName.setText(booking.employee.firstname + " " + booking.employee.lastname);
        discount.setText(booking.discount.percentage + "");
        price.setText(booking.price + "");

        discount.textProperty().addListener((obs, oldText, newText) -> {
            try {
                if ((bookingManager.validateDiscount(discount.getText()))) {
                    discountErrorLabel.setVisible(false);
                    Double newDiscount = Double.parseDouble(discount.getText().replaceAll(" ", ""));
                    newDiscount = bookingManager.convertToTwoDecimal(newDiscount);
                    price.setText(bookingManager.calculateNewPrice(booking, newDiscount));
                }
            } catch (IllegalArgumentException e) {
                discountErrorLabel.setText(e.getMessage());
                discountErrorLabel.setVisible(true);
            }
        });

        employeeId.textProperty().addListener((obs, oldText, newText) -> {
            try {
                if ((bookingManager.validateEmployeeId(employeeId.getText()))) {
                    employeeErrorLabel.setVisible(false);
                    Integer newEmployeeId = Integer.parseInt(employeeId.getText().replaceAll(" ", ""));
                    try {
                        employeeName.setText(bookingManager.getEmployeeName(newEmployeeId));
                    } catch (EmployeeNotFoundException e) {
                        employeeName.setText("");
                        employeeErrorLabel.setText(e.getMessage());
                        employeeErrorLabel.setVisible(true);
                    }
                } else {
                    employeeErrorLabel.setText("Please enter a number");
                    employeeErrorLabel.setVisible(true);
                }
            } catch (IllegalArgumentException e) {
                employeeErrorLabel.setText(e.getMessage());
                employeeErrorLabel.setVisible(true);
            }
        });
    }


    @FXML
    void backToBookingMenu() {
        sceneManagerSupplier.get().changeScene("bookingMenu");
    }

    @FXML
    void editBooking() {
        if (employeeErrorLabel.isVisible() || discountErrorLabel.isVisible()) {
            String errorMessage = "Booking could not be updated.";
            if (employeeErrorLabel.isVisible()) {
                errorMessage += " " + employeeErrorLabel.getText() + ".";
            }
            if (discountErrorLabel.isVisible()) {
                errorMessage += " " + discountErrorLabel.getText() + ".";
            }
            gui.Notifications.notifyError(errorMessage);
            return;
        }
        Integer newEmployeeId = Integer.parseInt(employeeId.getText().replaceAll(" ", ""));
        Double newDiscount = Double.parseDouble(discount.getText().replaceAll(" ", ""));
        Double newPrice = Double.parseDouble(price.getText().replaceAll(" ", ""));
        newPrice = bookingManager.convertToTwoDecimal(newPrice);
        newDiscount = bookingManager.convertToTwoDecimal(newDiscount);
        
        boolean changedBooking = bookingManager.editBooking(booking.id, newEmployeeId, newDiscount, newPrice);
        if (changedBooking) {
            gui.Notifications.notifyConfirm("Booking successfully updated");
        } else {
            gui.Notifications.notifyError("Something went wrong when updating. Please try again.");
        }
        sceneManagerSupplier.get().changeScene("bookingMenu");
    }

    @FXML
    void resetEditBookingFields() {
        employeeId.setText(booking.employee.id + "");
        employeeName.setText(booking.employee.firstname + " " + booking.employee.lastname);
        discount.setText(booking.discount.percentage + "");
        price.setText(booking.price + "");
        discountErrorLabel.setVisible(false);
        employeeErrorLabel.setVisible(false);
    }

}
