package gui;

import businesslogic.*;
import datarecords.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import javafx.scene.text.Text;
import org.controlsfx.control.tableview2.filter.filtereditor.SouthFilter;
import org.controlsfx.control.textfield.TextFields;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import static datarecords.ExtraType.*;


public class CreateBookingController {

    private final Supplier<SceneManager> sceneManagerSupplier;

    private final FlightManager flightManager;
    private final AirportManager airportManager;
    private final BookingManager bookingManager;
    private final TicketManager ticketManager;
    private final ClientManager clientManager;

    @FXML private TableView<Client> passengerTableView;

    @FXML private TableView<FlightPlan> tripTableView;
    @FXML private TableColumn<FlightPlan, Integer> tripNumberColumn;
    @FXML private TableColumn<FlightPlan, List<Flight>> flightsColumn;
    @FXML private TableColumn<FlightPlan, Double> priceColumn;
    @FXML private TableColumn<FlightPlan, Duration> durationColumn;

    @FXML private TableColumn<Client, Integer> tableColumnID;
    @FXML private TableColumn<Client, String> tableColumnFirstName;
    @FXML private TableColumn<Client, String> tableColumnLastName;
    @FXML private TableColumn<Client, LocalDate> tableColumnPBirthdate ;

    @FXML private TextField passengerSearchTextField;

    ObservableList<FlightPlan> tripObservableList = FXCollections.observableArrayList();

    ObservableList<Client> passengerObservableList = FXCollections.observableArrayList();
    @FXML private TextField inputDepartureTextField;
    @FXML private TextField inputDestinationTextField;
    @FXML private DatePicker dateDatePicker;

    //For Edit and Create Passenger:
    @FXML private TextField passengerFirstName;
    @FXML private TextField passengerLastName;
    @FXML private DatePicker passengerBirthDate;
    @FXML private Button saveNewPassengerBtn;
    @FXML private Button saveEditPassengerBtn;
    @FXML private Label firstNameErrMsg;
    @FXML private Label lastNameErrMsg;
    @FXML private Label birthdateErrMsg;
    @FXML private Label passengerSuccessMsg;
    @FXML private Label passengerExceptionMsg;
    //
    //------

    //For Customer
    @FXML private TableView<Client> customerTableView;
    @FXML ObservableList<Client> customerObservableist = FXCollections.observableArrayList();

    @FXML private TableColumn<Client, Integer> customerColumnID;
    @FXML private TableColumn<Client, String> customerColumnFN;
    @FXML private TableColumn<Client, String> customerColumnLN;
    @FXML private TableColumn<Client, LocalDate> customerColumnBD;
    @FXML private Client selectedCustomer;
    @FXML private Button editCustomerButton;
    @FXML private Button customerSearchBtn;
    @FXML private Button createCustomerBtn;
    @FXML private Button deleteCustomerBtn;
    @FXML private Pane eAndcCustomerPane;
    @FXML private Button selectCustomerButton;
    @FXML private VBox customerVBox;
    @FXML private Button customerBackToListBtn;
    @FXML private Button customerResetBtn;
    @FXML private Button customerSaveBtn;
    @FXML private TextField customerFirstName;
    @FXML private TextField customerLastName;
    @FXML private DatePicker customerBirthDate;
    @FXML private TextField customerSearchTextField;
    @FXML private Label customerFNErrMsg;
    @FXML private Label customerLNErrMsg;
    @FXML private Label customerBDErrMsg;
    @FXML private Label customerCreateSuccessMsg;
    @FXML private Button saveCustomerEditBtn;
    @FXML private Label customerExceptionMsg;

    //For tripPassengerTableView
    @FXML private TableView<Ticket> tripPassengerTableView;
    @FXML private TableColumn<Ticket, Integer> trip_P_Col_ID;
    @FXML private TableColumn<Ticket, Integer> trip_P_Col_Extras;
    @FXML private TableColumn<Ticket, String> trip_P_Col_Name;

    @FXML private Button selectPassengerButton;

    @FXML private CheckBox extraVegan;
    @FXML private CheckBox extraVegetarian;
    @FXML private CheckBox extraNormalFood;
    @FXML private CheckBox extraLegroom;
    @FXML private CheckBox extraLuggage;

    @FXML private ObservableList<Ticket> tripPassengerList = FXCollections.observableArrayList();

    @FXML private Button selectTripButton;
    @FXML private ComboBox<Integer> inputMaxStops;

    @FXML private TabPane bookingTabPane;
    @FXML private Tab registerPassengerTab;
    @FXML private Tab registerCustomerTab;
    @FXML private Tab bookingOverviewTab;
    @FXML private Tab tripSelectionTab;

    @FXML private Pane passengerOverviewPane;
    @FXML private Pane addMorePassengerPane;

    @FXML private Button editPassengerButton;
    @FXML private Pane eAndcPassengerPane;

    @FXML private Label overviewSelectedTrip;
    @FXML private Label overviewDateOfTrip;
    @FXML private Label overviewRegisteredPassengers;
    @FXML private Label overviewRegisteredCustomer;
    private FlightPlan selectedFLightPlan;
    private ArrayList<Client> passengers = new ArrayList<>();

    private Client selectedPassenger;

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
        setTripPassengerTableView();
    }

    @FXML
    private void setTripPassengerTableView() {
        if (selectedPassenger != null) {
            trip_P_Col_ID.setCellValueFactory(new PropertyValueFactory<>("passengerID"));
            trip_P_Col_Extras.setCellValueFactory(new PropertyValueFactory<>("extrasAsString"));
            trip_P_Col_Name.setCellValueFactory(new PropertyValueFactory<>("passengerFullName"));

            if (tripPassengerList.stream().anyMatch(ticket -> ticket.passengerID == selectedPassenger.id)) { //TODO
                Notifications.notifyWarning("This passenger is already added to the trip!");
            } else {
                tripPassengerList.addAll(new Ticket(selectedPassenger, false, passengerExtraSelection()));
            }
            tripPassengerTableView.setItems(tripPassengerList);

            resetExtraCheckBoxes();
        }
        registerCustomerTab.setDisable(false);

    }

    private List<Extra> passengerExtraSelection() {
        List<Extra> extras = new ArrayList<>();
        if (this.extraVegan.isSelected()) {
            extras.add(new Extra(20, FOOD_VEGAN));
        }
        if (this.extraVegetarian.isSelected()) {
            extras.add(new Extra(20, FOOD_VEGETARIAN));
        }
        if (this.extraNormalFood.isSelected()) {
            extras.add(new Extra(20, FOOD_NORMAL));
        }
        if (this.extraLegroom.isSelected()) {
            extras.add(new Extra(20, LEGROOM));
        }
        if (this.extraLuggage.isSelected()) {
            extras.add(new Extra(20, LUGGAGE));
        }
        return extras;
    }

    private void resetExtraCheckBoxes() {
        this.extraVegan.setSelected(false);
        this.extraVegetarian.setSelected(false);
        this.extraNormalFood.setSelected(false);
        this.extraLegroom.setSelected(false);
        this.extraLuggage.setSelected(false);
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
    private void handlePassengerSearchBtn() {
        if (!passengerSearchTextField.getText().isBlank()) {
            passengerObservableList.clear();
            try {
                passengerObservableList.addAll(clientManager.getByName(passengerSearchTextField.getText()));
                setPassengerTableView();
            } catch (Exception e) {
                System.out.println("search went wrong");
                System.out.println(e.getMessage());
            }
        } else {
            passengerDefault();
        }
    }

    @FXML
    private void handleCreatePassengerBtn() {
        toEandCPassenger();
        passengerFirstName.clear();
        passengerLastName.clear();
        passengerBirthDate.setValue(null);
        saveEditPassengerBtn.setVisible(false);
        saveNewPassengerBtn.setVisible(true);
    }

    @FXML
    private void handleDeletePassengerBtn() {
        System.out.println("Delete clicked");
        clientManager.deleteById(selectedPassenger);
        passengerDefault();
    }

    @FXML
    private void handleSaveNewPassengerBtn() {
        firstNameErrMsg.setVisible(false);
        lastNameErrMsg.setVisible(false);
        birthdateErrMsg.setVisible(false);
        boolean isValid = true;
        if (passengerFirstName.getText().isEmpty()) {
            firstNameErrMsg.setVisible(true);
            isValid = false;
        }
        if (passengerLastName.getText().isEmpty()) {
            lastNameErrMsg.setVisible(true);
            isValid = false;
        }
        if (passengerBirthDate.getValue() == null) {
            birthdateErrMsg.setVisible(true);
            isValid = false;
        }
        if (isValid) {
            String firstname = passengerFirstName.getText();
            String lastname = passengerLastName.getText();
            LocalDate birthdate = passengerBirthDate.getValue();
            Client newClient = new Client(firstname, lastname, birthdate);
            try {
                clientManager.insert(newClient);
                showPassengerSuccessMsg("Passenger created successfully!");
                handleResetPassengerBtn();
            } catch (IllegalArgumentException e) {
                showExceptionMsg(passengerExceptionMsg, e.getMessage());
            }
        }


    }

    @FXML
    private void handleEditPassengerBtn() {
        toEandCPassenger();
        saveNewPassengerBtn.setVisible(false);
        saveEditPassengerBtn.setVisible(true);
        passengerFirstName.setText(selectedPassenger.firstname);
        passengerLastName.setText(selectedPassenger.lastname);
        LocalDate birthDate = selectedPassenger.birthdate;
        passengerBirthDate.setValue(birthDate);
   }

   @FXML
   private void handleSaveEditPassengerBtn() {
        int id = selectedPassenger.id;
       firstNameErrMsg.setVisible(false);
       lastNameErrMsg.setVisible(false);
       birthdateErrMsg.setVisible(false);
       boolean isValid = true;
       if (passengerFirstName.getText().isEmpty()) {
           firstNameErrMsg.setVisible(true);
           isValid = false;
       }
       if (passengerLastName.getText().isEmpty()) {
           lastNameErrMsg.setVisible(true);
           isValid = false;
       }
       if (passengerBirthDate.getValue() == null) {
           birthdateErrMsg.setVisible(true);
           isValid = false;
       }

    if (isValid) {
        String firstname = passengerFirstName.getText();
        String lastname = passengerLastName.getText();
        LocalDate birthdate = passengerBirthDate.getValue();
        Client newClient = new Client(id, firstname, lastname, birthdate);
        try {
            clientManager.updateById(newClient);
            showPassengerSuccessMsg("Passenger edited successfully!");
            handleResetPassengerBtn();
        } catch (IllegalArgumentException e) {
            showExceptionMsg(passengerExceptionMsg, e.getMessage());
        }
    }

       System.out.println("edit saved!");
   }



    @FXML
   private void toEandCPassenger() {
   addMorePassengerPane.setVisible(false);
   eAndcPassengerPane.setVisible(true);
   }

   @FXML
   private void handleBackListBtn() {
        eAndcPassengerPane.setVisible(false);
        addMorePassengerPane.setVisible(true);
        passengerDefault();
   }

   @FXML
   private void handleResetPassengerBtn() {
        passengerFirstName.clear();
        passengerLastName.clear();
        passengerBirthDate.setValue(null);
   }

    @FXML
    private void passengerDefault() {
        try {
            editPassengerButton.setDisable(true);
            passengerObservableList.clear();
            clientManager.refresh();
            passengerObservableList.addAll(clientManager.getAllClient());
            setPassengerTableView();

        } catch (Exception e) {
            System.out.println("went wrong!");
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void setPassengerTableView() {
        passengerObservableList.sort(Comparator.comparing(Client::getId));
        tableColumnID.setCellValueFactory(new PropertyValueFactory<>("id"));
        tableColumnFirstName.setCellValueFactory(new PropertyValueFactory<>("firstname"));
        tableColumnLastName.setCellValueFactory(new PropertyValueFactory<>("lastname"));
        tableColumnPBirthdate.setCellValueFactory(new PropertyValueFactory<>("birthdate"));
        passengerTableView.setItems(passengerObservableList);
        setupPassengerSelectionOnClick();
    }

    @FXML
    private void switchPassengerPane() {
        addMorePassengerPane.setVisible(true);
        passengerDefault();
        handlePassengerSearchBtn();
        passengerOverviewPane.setVisible(false);
        selectPassengerButton.setDisable(true);
    }

    @FXML
    private void showPassengerSuccessMsg(String message) {
        passengerSuccessMsg.setText(message);
        passengerSuccessMsg.setVisible(true);
        Timeline timeline = new Timeline();
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(2), e -> passengerSuccessMsg.setVisible(false)));
        timeline.setCycleCount(1);
        timeline.play();
    }

    @FXML
    private void showExceptionMsg(Label label, String message) {
        label.setText(message);
        label.setVisible(true);
        Timeline timeline = new Timeline();
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(2), e -> label.setVisible(false)));
        timeline.setCycleCount(1);
        timeline.play();
    }

    //Customer Helper
    @FXML
    private void showCustomerSuccessMsg(String message) {
        customerCreateSuccessMsg.setText(message);
        customerCreateSuccessMsg.setVisible(true);
        Timeline timeline = new Timeline();
        timeline.getKeyFrames().add(new KeyFrame(Duration.seconds(2), e -> customerCreateSuccessMsg.setVisible(false)));
        timeline.setCycleCount(1);
        timeline.play();
    }



    //For Customer
    @FXML
    private void setCustomerTableView() {
        customerObservableist.sort(Comparator.comparing(Client::getId));
        customerColumnID.setCellValueFactory(new PropertyValueFactory<>("id"));
        customerColumnFN.setCellValueFactory(new PropertyValueFactory<>("firstname"));
        customerColumnLN.setCellValueFactory(new PropertyValueFactory<>("lastname"));
        customerColumnBD.setCellValueFactory(new PropertyValueFactory<>("birthdate"));
        customerTableView.setItems(customerObservableist);
        setupCustomerSelectOnClick();
    }

    @FXML
    private void customerDefault() {
        try {
            System.out.println("In customer pane");
            editCustomerButton.setDisable(true);
            customerObservableist.clear();
            clientManager.refresh();
            customerObservableist.addAll(clientManager.getAllClient());
            setCustomerTableView();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private void handleCreateCustomerBtn() {
        customerVBox.setVisible(false);
        selectCustomerButton.setVisible(false);
        eAndcCustomerPane.setVisible(true);
        handleCustomerResetBtn();
        customerSaveBtn.setVisible(true);
        saveCustomerEditBtn.setVisible(false);
    }

    @FXML
    private void handleCustomerBackToList() {
        eAndcCustomerPane.setVisible(false);
        customerVBox.setVisible(true);
        selectCustomerButton.setVisible(true);
        customerDefault();
    }

    @FXML
    private void handleCustomerSaveBtn() {
       customerFNErrMsg.setVisible(false);
       customerLNErrMsg.setVisible(false);
       customerBDErrMsg.setVisible(false);
       boolean isValid = true;
        if (customerFirstName.getText().isEmpty()) {
            customerFNErrMsg.setVisible(true);
            isValid = false;
        }
        if (customerLastName.getText().isEmpty()) {
            customerLNErrMsg.setVisible(true);
            isValid = false;
        }
        if (customerBirthDate.getValue() == null) {
            customerBDErrMsg.setVisible(true);
            isValid = false;
        }
        if (isValid) {
            String firstname = customerFirstName.getText();
            String lastname = customerLastName.getText();
            LocalDate birthdate = customerBirthDate.getValue();
            Client newClient = new Client(firstname, lastname, birthdate);
            try {
                clientManager.insert(newClient);
                showCustomerSuccessMsg("Customer Created successfully!");
                handleCustomerResetBtn();
            } catch (IllegalArgumentException e) {
                showExceptionMsg(customerExceptionMsg, e.getMessage());

            }
        }
    }

    @FXML
    private void handleSaveCustomerEditBtn() {
        customerFNErrMsg.setVisible(false);
        customerLNErrMsg.setVisible(false);
        customerBDErrMsg.setVisible(false);
        boolean isValid = true;
        if (customerFirstName.getText().isEmpty()) {
            customerFNErrMsg.setVisible(true);
            isValid = false;
        }
        if (customerLastName.getText().isEmpty()) {
            customerLNErrMsg.setVisible(true);
            isValid = false;
        }
        if (customerBirthDate.getValue() == null) {
            customerBDErrMsg.setVisible(true);
            isValid = false;
        }
        if (isValid) {
            int id = selectedCustomer.id;
            String firstname = customerFirstName.getText();
            String lastname = customerLastName.getText();
            LocalDate birthdate = customerBirthDate.getValue();
            Client newClient = new Client(id,firstname, lastname, birthdate);
            try {
                clientManager.updateById(newClient);
                showCustomerSuccessMsg("Customer Edited successfully!");
                handleCustomerResetBtn();
            } catch (IllegalArgumentException e) {
                showExceptionMsg(customerExceptionMsg, e.getMessage());

            }
        }
    }

    @FXML
    private void handleCustomerResetBtn() {
        customerFirstName.clear();
        customerLastName.clear();
        customerBirthDate.setValue(null);
    }

    @FXML
    private void handleEditCustomerBtn() {
        customerVBox.setVisible(false);
        selectCustomerButton.setVisible(false);
        eAndcCustomerPane.setVisible(true);
       customerFirstName.setText(selectedCustomer.firstname);
       customerLastName.setText(selectedCustomer.lastname);
       customerBirthDate.setValue(selectedCustomer.birthdate);
       customerSaveBtn.setVisible(false);
       saveCustomerEditBtn.setVisible(true);
    }

    @FXML
    private void handleDeleteCustomerBtn() {
        clientManager.deleteById(selectedCustomer);
        customerDefault();
    }

    @FXML
    private void handleCustomerSearchBtn() {
        if (!customerSearchTextField.getText().isBlank()) {
            customerObservableist.clear();
            try {
                customerObservableist.addAll(clientManager.getByName(customerSearchTextField.getText()));
                setCustomerTableView();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            customerDefault();
        }
    }

    @FXML
    private void switchToMenu() {
        sceneManagerSupplier.get().changeScene("home");
    }

    public CreateBookingController(Supplier<SceneManager> sceneManagerSupplier, FlightManager flightManager, AirportManager airportManager, BookingManager bookingManager, TicketManager ticketManager, ClientManager clientManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.flightManager = flightManager;
        this.airportManager = airportManager;
        this.bookingManager = bookingManager;
        this.ticketManager = ticketManager;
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
        tripTableView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                TablePosition position = tripTableView.getSelectionModel().getSelectedCells().get(0);
                int row = position.getRow();
                selectedFLightPlan = tripTableView.getItems().get(row);
                System.out.println("Trip selected: " + selectedFLightPlan.getId());
                selectTripButton.setDisable(false);
            }
        });


    }
    private void setupPassengerSelectionOnClick() {
        passengerTableView.setOnMouseClicked(e -> {
            TablePosition position = passengerTableView.getSelectionModel().getSelectedCells().get(0);
            int row = position.getRow();
            selectedPassenger = passengerTableView.getItems().get(row);
            System.out.println("Passenger selected: " + selectedPassenger.getId());
            editPassengerButton.setDisable(false);
            selectPassengerButton.setDisable(false);
        });
    }

    @FXML
    private void saveBooking() {
        ArrayList<Ticket> tickets = null;
        ArrayList<Flight> flights = selectedFLightPlan.getFlightsAsList();
        Client customer = selectedCustomer;

        try {
            Booking newBooking = bookingManager.saveBooking(tickets, flights, customer);
            saveTickets(newBooking);
            Notifications.notifyConfirm("Successfully saved the booking!");
        } catch (NoPassengersSelectedException e) {
            Notifications.notifyError("You have to select at least one passenger!");
            System.out.println(e.getMessage());
        }
    }

    private void saveTickets(Booking booking) {
        for (Client passenger : passengers) {
            for (Flight flight : selectedFLightPlan.getFlightsAsList())
                ticketManager.insert(passenger, flight, "", false, new ArrayList<Extra>(), booking);
        }
    }

    private void setupCustomerSelectOnClick() {
        customerTableView.setOnMouseClicked(e -> {
            TablePosition position = customerTableView.getSelectionModel().getSelectedCells().get(0);
            int row = position.getRow();
            selectedCustomer = customerTableView.getItems().get(row);
            System.out.println("Customer selected " + selectedCustomer.getId());
            editCustomerButton.setDisable(false);
            selectCustomerButton.setDisable(false);
        });
    }

}
