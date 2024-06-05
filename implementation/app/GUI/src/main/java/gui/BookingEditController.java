package gui;

import businesslogic.BookingManager;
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
    private TextField customerNameBirthdate;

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
        discountErrorLabel.setVisible(false);
        booking = bookingManager.getSelectedBooking();
        employeeId.setText(booking.employee.id + "");
        employeeName.setText(booking.employee.firstname + " " + booking.employee.lastname);
        discount.setText(booking.discount.percentage + "%");
        price.setText(booking.price + "€");

        discount.textProperty().addListener((obs, oldText, newText) -> {
            if ((bookingManager.validateDiscount(discount.getText()))) {
                discountErrorLabel.setVisible(false);
                Double newDiscount = Double.parseDouble(discount.getText().replaceAll("%", "").replaceAll(" ", ""));
                price.setText((booking.price * (1 - ((newDiscount - booking.discount.percentage) / 100))) + "€");
            } else {
                discountErrorLabel.setVisible(true);
                throw new IllegalArgumentException("Please provide a discount in the format \"00.0%\" with max 25.0%");
            }
        });

    }

    @FXML
    void backToBookingMenu() {
        sceneManagerSupplier.get().changeScene("bookingMenu");
    }

    @FXML
    void editBooking() {

        Integer newEmployeeId = Integer.parseInt(employeeId.getText().replaceAll(" ", ""));
        Double newDiscount = Double.parseDouble(discount.getText().replaceAll("%", "").replaceAll(" ", ""));
        Double temp = newDiscount * 100;
        newDiscount = temp.shortValue() / 100.0;
        Double newPrice = Double.parseDouble(price.getText().replaceAll("€", "").replaceAll(" ", ""));
        temp = newPrice * 100;
        newPrice = temp.shortValue() / 100.0;
        boolean changedBooking = bookingManager.editBooking(booking.id, newEmployeeId, newDiscount, newPrice);
        if (changedBooking) {
            gui.Notifications.notifyConfirm("Booking successfully updated");

            System.out.println("This should be a notification that it worked");
        }
        sceneManagerSupplier.get().changeScene("bookingMenu");
    }

    @FXML
    void resetEditBookingFields() {
        initialize();
    }

}
