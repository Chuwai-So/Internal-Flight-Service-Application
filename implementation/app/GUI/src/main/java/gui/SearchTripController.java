package gui;


import businesslogic.EmployeeManager;
import businesslogic.RouteManager;
import datarecords.Employee;
import datarecords.Route;
import datarecords.Trip;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.event.ActionEvent;

import java.util.Date;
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


    @FXML private CheckBox priceCheckBox;
    @FXML private CheckBox durationCheckBox;

    @FXML private Button searchButton;
    @FXML private Button backToMenuButton;
    @FXML private Button selectTripButton;

    // Hier können Sie die Logik für die Interaktionen mit der Benutzeroberfläche implementieren
    // Zum Beispiel können Sie hier die Aktionen für die Buttons definieren

    @FXML
    public void initialize() {
        airlineColumn.setCellValueFactory(new PropertyValueFactory<>("airline"));
        
    }

    @FXML
    private void handleSearchButton(ActionEvent event) {
        // Implementieren Sie hier die Logik für die Suche nach Reisen
    }

    @FXML
    private void handleBackToMenuButton(ActionEvent event) {
        // Implementieren Sie hier die Logik für die Rückkehr zum Menü
    }

    @FXML
    private void handleSelectTripButton(ActionEvent event) {
        // Implementieren Sie hier die Logik für die Auswahl einer Reise
    }

    // Weitere Methoden und Felder können hier hinzugefügt werden


    @FXML
    private void switchToMenu() {
        sceneManagerSupplier.get().changeScene("customerView");
    }

    public SearchTripController(Supplier<SceneManager> sceneManagerSupplier) {
        this.sceneManagerSupplier = sceneManagerSupplier;
    }

}
