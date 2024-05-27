package gui;

import businesslogic.AirportManager;
import businesslogic.FlightManager;
import businesslogic.ClientManager;
import datarecords.Airport;
import datarecords.Flight;
import datarecords.FlightPlan;
import datarecords.Client;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import org.controlsfx.control.tableview2.filter.filtereditor.SouthFilter;
import org.controlsfx.control.textfield.TextFields;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;


public class CreateBookingController {

    private final Supplier<SceneManager> sceneManagerSupplier;

    private final FlightManager flightManager;
    private final AirportManager airportManager;

    private final ClientManager clientManager;

    @FXML
    private TableView<FlightPlan> tripTableView;

    @FXML
    private TableView<Client> passengerTableView;
    @FXML
    private TableColumn<FlightPlan, Integer> tripNumberColumn;
    @FXML
    private TableColumn<FlightPlan, List<Flight>> flightsColumn;
    @FXML
    private TableColumn<FlightPlan, Double> priceColumn;
    @FXML
    private TableColumn<FlightPlan, Duration> durationColumn;

    @FXML
    private TableColumn<Client, Integer> tableColumnID;

    @FXML
    private TableColumn<Client, String> tableColumnFirstName;

    @FXML
    private TableColumn<Client, String> tableColumnLastName;

    @FXML
    private TableColumn<Client, LocalDate> tableColumnPBirthdate ;


    @FXML private TextField passengerSearchTextField;

    ObservableList<FlightPlan> tripObservableList = FXCollections.observableArrayList();

    ObservableList<Client> passengerObservableList = FXCollections.observableArrayList();

    @FXML
    private TextField inputDepartureTextField;
    @FXML
    private TextField inputDestinationTextField;
    @FXML
    private DatePicker dateDatePicker;

    //For Edit and Create Passenger:
    @FXML
    private TextField passengerFirstName;
    @FXML
    private TextField passengerLastName;
    @FXML
    private DatePicker passengerBirthDate;
    @FXML
    private Button saveNewPassengerBtn;
    @FXML
    private Button saveEditPassengerBtn;
    //





    @FXML
    private Button selectTripButton;
    @FXML
    private ComboBox<Integer> inputMaxStops;

    @FXML
    private Button buttonSwitchAirports;

    @FXML
    private TabPane bookingTabPane;
    @FXML
    private Tab tripSelectionTab;
    @FXML
    private Tab registerPassengerTab;
    @FXML
    private Tab registerCustomerTab;
    @FXML
    private Tab bookingOverviewTab;

    @FXML
    private Pane passengerOverviewPane;

    //For elements in addMorePassengerPane:
    @FXML
    private Pane addMorePassengerPane;
    @FXML
    private Button editPassengerButton;

    @FXML
    private Pane eAndcPassengerPane;

    final List<String> selectedAirports = new ArrayList<>();
    @FXML
    private MenuButton choices;

    private FlightPlan selectedFLightPlan;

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
        String firstname = passengerFirstName.getText();
        String lastname = passengerLastName.getText();
        LocalDate birthdate = passengerBirthDate.getValue();
        Client newClient = new Client(firstname, lastname, birthdate);
        System.out.println(newClient);
        clientManager.insert(newClient);
        System.out.println("New Client Added");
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
       String firstname = passengerFirstName.getText();
       String lastname = passengerLastName.getText();
       LocalDate birthdate = passengerBirthDate.getValue();
       Client newClient = new Client(id, firstname, lastname, birthdate);
       clientManager.updateById(newClient);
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
    }


    @FXML
    private void switchToMenu() {
        sceneManagerSupplier.get().changeScene("customerView");
    }

    public CreateBookingController(Supplier<SceneManager> sceneManagerSupplier, FlightManager flightManager, AirportManager airportManager, ClientManager clientManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.flightManager = flightManager;
        this.airportManager = airportManager;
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


    } private void setupPassengerSelectionOnClick() {

        passengerTableView.setOnMouseClicked(e -> {
            TablePosition position = passengerTableView.getSelectionModel().getSelectedCells().get(0);
            int row = position.getRow();
            selectedPassenger = passengerTableView.getItems().get(row);
            System.out.println("Passenger selected: " + selectedPassenger.getId());
            editPassengerButton.setDisable(false);
        });
    }

}
