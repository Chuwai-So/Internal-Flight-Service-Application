package gui;


import businesslogic.EmployeeManager;
import businesslogic.RouteManager;
import datarecords.Employee;
import datarecords.Route;
import datarecords.Trip;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.event.ActionEvent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.function.Supplier;


public class SearchTripController {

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
    @FXML private TextField inputStopAmount;

    @FXML private CheckBox priceCheckBox;
    @FXML private CheckBox durationCheckBox;

    @FXML private Button searchButton;
    @FXML private Button backToMenuButton;
    @FXML private Button selectTripButton;

    final List<String> selectedAirports = new ArrayList<>();
    @FXML private MenuButton choices;

    @FXML private ComboBox<Integer> inputMaxStops;

    @FXML
    public void initialize() {
        airlineColumn.setCellValueFactory(new PropertyValueFactory<>("airline"));

        inputMaxStops.getItems().addAll(List.of(1,2,3,4,5));
        initializeAirportSelection();
    }

    @FXML
    private void handleSearchButton(ActionEvent event) {
        for (String s : selectedAirports) {
            System.out.println(s);
        }
        System.out.println(inputMaxStops.getValue());
    }

    @FXML
    private void handleBackToMenuButton(ActionEvent event) {
        // Implementieren Sie hier die Logik für die Rückkehr zum Menü
    }

    @FXML
    private void handleSelectTripButton(ActionEvent event) {
        // Implementieren Sie hier die Logik für die Auswahl einer Reise
    }

    @FXML
    private void switchToMenu() {
        sceneManagerSupplier.get().changeScene("customerView");
    }

    public SearchTripController(Supplier<SceneManager> sceneManagerSupplier) {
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
