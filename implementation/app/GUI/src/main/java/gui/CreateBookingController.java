package gui;

import businesslogic.*;
import datarecords.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import org.controlsfx.control.textfield.TextFields;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;


public class CreateBookingController {

    private final Supplier<SceneManager> sceneManagerSupplier;

    private final FlightManager flightManager;
    private final AirportManager airportManager;
    private final BookingManager bookingManager;
    private final TicketManager ticketManager;
    private final EmployeeManager employeeManager;
    private final ClientManager clientManager;

    @FXML private TableView<FlightPlan> tripTableView;
    @FXML private TableColumn<FlightPlan, Integer> tripNumberColumn;
    @FXML private TableColumn<FlightPlan, List<Flight>> flightsColumn;
    @FXML private TableColumn<FlightPlan, Double> priceColumn;
    @FXML private TableColumn<FlightPlan, Duration> durationColumn;

    ObservableList<FlightPlan> tripObservableList = FXCollections.observableArrayList();

    @FXML private TextField inputDepartureTextField;
    @FXML private TextField inputDestinationTextField;
    @FXML private DatePicker dateDatePicker;

    @FXML private Button selectTripButton;
    @FXML private ComboBox<Integer> inputMaxStops;

    @FXML private TabPane bookingTabPane;
    @FXML private Tab registerPassengerTab;
    @FXML private Tab registerCustomerTab;
    @FXML private Tab bookingOverviewTab;

    @FXML private Pane passengerOverviewPane;
    @FXML private Pane addMorePassengerPane;

    @FXML private Label overviewSelectedTrip;
    @FXML private Label overviewDateOfTrip;
    @FXML private Label overviewRegisteredPassengers;
    @FXML private Label overviewRegisteredCustomer;
    private FlightPlan selectedFLightPlan;
    private ArrayList<Client> passengers = new ArrayList<>();


    @FXML
    public void initialize() {

        tripNumberColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        flightsColumn.setCellValueFactory(new PropertyValueFactory<>("flights"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("distance"));
        durationColumn.setCellValueFactory(new PropertyValueFactory<>("duration"));

        inputMaxStops.getItems().addAll(List.of(0, 1, 2, 3, 4, 5));
        System.out.println(tripObservableList.toString());

        List<String> autoCompleteAirports = airportManager.getAllAirportNames();

        TextFields.bindAutoCompletion(inputDepartureTextField, autoCompleteAirports);
        TextFields.bindAutoCompletion(inputDestinationTextField, autoCompleteAirports);

        setupTripSelectionOnClick();
    }

    @FXML
    private void handleSearchButton() {
        if (!inputDepartureTextField.getText().isBlank()) {
            if (!inputDestinationTextField.getText().isBlank()) {
                if (dateDatePicker.getValue() != null) {
                    if (!dateDatePicker.getValue().isBefore(LocalDate.now())) {
                        try {
                            selectTripButton.setDisable(false);
                            tripObservableList.clear();
                            tripObservableList.addAll(flightManager.getBestFlightPlans(
                                    new Airport(inputDepartureTextField.getText()),
                                    new Airport(inputDestinationTextField.getText()),
                                    inputMaxStops.getValue(),
                                    dateDatePicker.getValue(),
                                    1, 5));
                            tripObservableList.sort(Comparator.comparing(FlightPlan::getId));
                            tripTableView.setItems(tripObservableList);
                        } catch (Exception e) {
                            System.out.println("No trips found!");
                        }
                    } else {
                        System.out.println("You can't select a past date!");
                    }
                } else {
                    System.out.println("Please choose a date!");
                }
            } else {
                System.out.println("Please enter a destination!");
            }
        } else {
            System.out.println("Please enter a departure!");
        }
    }

    @FXML
    private void handleSelectTripButton() {
        System.out.println("You selected trip: " + selectedFLightPlan.getId() + " for the booking!");
        registerPassengerTab.setDisable(false);
        bookingTabPane.getSelectionModel().selectNext();
    }

    @FXML
    private void handleSelectPassengerButton() {
        addMorePassengerPane.setVisible(false);
        passengerOverviewPane.setVisible(true);
    }

    @FXML
    private void handleFinalizePassengerButton() {
        registerCustomerTab.setDisable(false);
        bookingTabPane.getSelectionModel().selectNext();
    }

    @FXML
    private void handleSelectCustomerButton() {
        bookingOverviewTab.setDisable(false);
        bookingTabPane.getSelectionModel().selectNext();

        System.out.println("loading booking details..");
        overviewSelectedTrip.setText(selectedFLightPlan.getFlights());
        overviewDateOfTrip.setText(selectedFLightPlan.list.getFirst().start.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        overviewRegisteredPassengers.setText("-");
        overviewRegisteredCustomer.setText("-");
    }

    @FXML
    private void switchPassengerPane() {
        addMorePassengerPane.setVisible(true);
        passengerOverviewPane.setVisible(false);
    }

    @FXML
    private void switchToMenu() {
        sceneManagerSupplier.get().changeScene("customerView");
    }

    public CreateBookingController(Supplier<SceneManager> sceneManagerSupplier, FlightManager flightManager, AirportManager airportManager, BookingManager bookingManager, TicketManager ticketManager, EmployeeManager employeeManager, ClientManager clientManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.flightManager = flightManager;
        this.airportManager = airportManager;
        this.bookingManager = bookingManager;
        this.ticketManager = ticketManager;
        this.employeeManager = employeeManager;
        this.clientManager = clientManager;
    }

    @FXML
    private void switchAirportsInputs() {
        String departure = inputDepartureTextField.getText();
        String destination = inputDestinationTextField.getText();
        inputDepartureTextField.setText(destination);
        inputDestinationTextField.setText(departure);
    }

    private void setupTripSelectionOnClick() {
        //employeeManager.setSelectedEmployee(null);
        //selectedEmployee = null;
        tripTableView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                TablePosition position = tripTableView.getSelectionModel().getSelectedCells().get(0);
                int row = position.getRow();
                selectedFLightPlan = tripTableView.getItems().get(row);
                //employeeManager.setSelectedEmployee(selectedEmployee);
                System.out.println("Trip selected: " + selectedFLightPlan.getId());
            }
        });
    }

    @FXML
    private void saveBooking() throws EmployeeNotFoundException {
        double price = 300;
        Employee employee = employeeManager.getSpecific(1);
        ArrayList<Ticket> tickets = null;
        ArrayList<Flight> flights = selectedFLightPlan.getFlightsAsList();
        double discount = 0;
        ArrayList<Client> passengers = null;
        Client customer = clientManager.getById(3);

        Booking newBooking = bookingManager.saveBooking(price, employee, tickets, flights, discount, passengers, customer);
        saveTickets(newBooking);

        System.out.println("You saved the booking and tickets!");
    }

    private void saveTickets(Booking booking) {
        for (Client passenger : passengers) {
            for (Flight flight : selectedFLightPlan.getFlightsAsList())
                ticketManager.insert(passenger, flight, "", false, new ArrayList<Extra>(), booking);
        }
    }

}
