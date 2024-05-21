package gui;

import businesslogic.BookingManager;

import java.util.function.Supplier;

public class BookingEditController {
    private final Supplier<SceneManager> sceneManagerSupplier;
    private final BookingManager bookingManager;

    public BookingEditController(Supplier<SceneManager> sceneManagerSupplier, BookingManager bookingManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.bookingManager = bookingManager;
    }

    public void editBooking() {

    }

    public void resetBooking() {

    }
}
