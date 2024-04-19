package gui;


import datarecords.Employee;
import datarecords.Route;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.function.Supplier;
import org.controlsfx.control.*;
import org.controlsfx.control.textfield.TextFields;


public class CreateBookingController {

    private final Supplier<SceneManager> sceneManagerSupplier;

    @FXML private Pane rootPane;
    @FXML private Label titleLabel;
    @FXML private TableView<?> tripTableView;

    @FXML private TableColumn<Route, String> airlineColumn;
    @FXML private TableColumn<Route, String> departureColumn;
    @FXML private TableColumn<Route, String> destinationColumn;
    @FXML private TableColumn<Route, String> priceColumn;
    @FXML private TableColumn<Route, String> departureTimeColumn;
    @FXML private TableColumn<Route, Date> dateColumn;
    @FXML private TableColumn<Route, String> durationColumn;

    ObservableList<Employee> TripObservableList = FXCollections.observableArrayList();

    @FXML private TextField inputDepartureTextField;
    @FXML private TextField inputDestinationTextField;
    @FXML private DatePicker dateDatePicker;

    @FXML private Button searchButton;
    @FXML private Button backToMenuButton;
    @FXML private Button selectTripButton;
    @FXML private ComboBox<Integer> inputMaxStops;

    @FXML private TabPane bookingTabPane;
    @FXML private Tab tripSelectionTab;
    @FXML private Tab registerPassengerTab;
    @FXML private Tab registerCustomerTab;
    @FXML private Tab bookingOverviewTab;

    @FXML private Pane passengerOverviewPane;
    @FXML private Pane addMorePassengerPane;

    final List<String> selectedAirports = new ArrayList<>();
    @FXML private MenuButton choices;

    @FXML
    public void initialize() {
        airlineColumn.setCellValueFactory(new PropertyValueFactory<>("airline"));

        inputMaxStops.getItems().addAll(List.of(1,2,3,4,5));
        initializeAirportSelection();

        String[] autoComplete = {"Hello", "Welcome"};
        //TextFields.bindAutoCompletion(inputDepartureTextField, autoComplete);
    }

    @FXML
    private void handleSearchButton() {
        if (!inputDepartureTextField.getText().isBlank()) {
            if (!inputDestinationTextField.getText().isBlank()) {
                if (dateDatePicker.getValue() != null) {
                    selectTripButton.setDisable(false);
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
    private void switchPassengerPane() {
        addMorePassengerPane.setVisible(true);
        passengerOverviewPane.setVisible(false);
    }

    @FXML
    private void switchToMenu() {
        sceneManagerSupplier.get().changeScene("customerView");
    }

    public CreateBookingController(Supplier<SceneManager> sceneManagerSupplier) {
        this.sceneManagerSupplier = sceneManagerSupplier;
    }

    private void initializeAirportSelection() {
        choices.getItems().clear();
        final List<CheckMenuItem> items = Arrays.asList(
                new CheckMenuItem("Lufthansa"),
                new CheckMenuItem("Emirates"),
                new CheckMenuItem("British Airways"),
                new CheckMenuItem("Delta Air Lines")
        );
        choices.getItems().addAll(items);

        for (final CheckMenuItem item : items) {
            item.selectedProperty().addListener((observableValue, oldValue, newValue) -> {
                if (newValue) {
                    selectedAirports.add(item.getText());
                } else {
                    selectedAirports.remove(item.getText());
                }
            });
        }
    }

}
