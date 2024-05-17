package gui;


import businesslogic.DashboardManager;
import datarecords.Booking;
import datarecords.ExtraType;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.*;
import javafx.scene.control.*;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.control.DatePicker;
import javafx.scene.shape.Line;

import java.net.URL;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.function.Supplier;

public class DashboardController implements Initializable {


    private final Supplier<SceneManager> sceneManagerSupplier;

    private final DashboardManager dashboardManager;

    @FXML
    private Button backToMenuButton;

    @FXML
    private Label BookingCountLabel;

    @FXML
    private Label SalesVolumeLabel;

    //Pie Chart Controlls

    @FXML
    private Button UpdatePieChart;

    @FXML
    private Button clearPieChartButton;

    @FXML
    private PieChart extraPieChart;

    @FXML
    private DatePicker pieChartEnd;

    @FXML
    private DatePicker pieChartStart;

    @FXML
    private Label bookingsFoundLabel;


    // Line Chart Controlls


    @FXML
    private LineChart<String, Number> salesLineChart;

    @FXML
    private DatePicker lineChartEnd;

    @FXML
    private DatePicker lineChartStart;

    @FXML
    private Button UpdateLineChart;

    @FXML
    private Button clearLineChartButton;

    @FXML
    private CheckBox salesValueDivider100;

    @FXML
    private CheckBox salesValueDivider1000;


    public DashboardController(Supplier<SceneManager> sceneManagerSupplier, DashboardManager dashboardManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.dashboardManager = dashboardManager;
    }

    public void backToMenu() {
        sceneManagerSupplier.get().changeScene("customerView");
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        String money = dashboardManager.getAllBookingsSalesValue() + "€";
        SalesVolumeLabel.setText(money);
        String count = String.valueOf(dashboardManager.getAllBookingsCount());
        BookingCountLabel.setText(count);
        bookingsFoundLabel.setVisible(false);

        // Add event handler to salesValueDivider100
        salesValueDivider100.setOnAction(event -> {
            if (salesValueDivider100.isSelected()) {
                salesValueDivider1000.setSelected(false);
            }
        });

        // Add event handler to salesValueDivider1000
        salesValueDivider1000.setOnAction(event -> {
            if (salesValueDivider1000.isSelected()) {
                salesValueDivider100.setSelected(false);
            }
        });
    }


    public void updateLineChart() {

        clearLineChart();

        //check if salesValue should be divided for better visibility
       double divider = 0.0;

        if (salesValueDivider100.isSelected()) {
            divider = 100.0;
        } else if (salesValueDivider1000.isSelected()) {
            divider = 1000.0;
        }


        // Datumswerte aus den DatePickers abrufen
        LocalDate startDate = lineChartStart.getValue();
        LocalDate endDate = lineChartEnd.getValue();
        // Zeitzone des Systems abrufen
        ZoneId zoneId = ZoneId.systemDefault();
        // Start- und End-Datum in ZonedDateTime-Objekte umwandeln
        ZonedDateTime start = startDate.atStartOfDay(zoneId);
        ZonedDateTime end = endDate.atStartOfDay(zoneId);

        if (start.isEqual(end)) {
            end = end.plusHours(24);
        }

        if (end.isBefore(start)) {
            ZonedDateTime placeholder = null;
            placeholder = end;
            end = start;
            start = placeholder;
        }


        // check
        System.out.println(end);
        System.out.println(start);


        List<Booking> bookings = dashboardManager.getBookingsInTimeframe(start, end);
        //get all bookings in the timeframe

        List<ZonedDateTime> days = dashboardManager.getDaysInBetweenBoundaries(start, end);
        // list with all the dates of the days in the boundaries

        XYChart.Series<String, Number> seriesBookings = new XYChart.Series();
        XYChart.Series<String, Number> seriesSalesValue = new XYChart.Series();


        for (ZonedDateTime zonedDateTime : days) {
            int bookingCountForDay = dashboardManager.dpgBookingCountPerDay(bookings, zonedDateTime);
            Double salesValueForDay = dashboardManager.dpgSalesValuePerDay(bookings, zonedDateTime, divider);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String dateString = zonedDateTime.format(formatter);

            seriesBookings.getData().add(new XYChart.Data<>(dateString, bookingCountForDay));
            seriesSalesValue.getData().add(new XYChart.Data<>(dateString, salesValueForDay));
        }

        seriesBookings.setName("Bookings");
        seriesSalesValue.setName("Sales Value");
        salesLineChart.getData().add(seriesBookings);
        salesLineChart.getData().add(seriesSalesValue);
    }


    public void clearLineChart() {
        salesLineChart.getData().clear();
    }

    public void updatePieChart(){

        clearPieChart();

        // Datumswerte aus den DatePickers abrufen
        LocalDate startDate = pieChartStart.getValue();
        LocalDate endDate = pieChartEnd.getValue();
        // Zeitzone des Systems abrufen
        ZoneId zoneId = ZoneId.systemDefault();
        // Start- und End-Datum in ZonedDateTime-Objekte umwandeln
        ZonedDateTime start = startDate.atStartOfDay(zoneId);
        ZonedDateTime end = endDate.atStartOfDay(zoneId);

        List<Booking> bookings = dashboardManager.getBookingsInTimeframe(start, end);


        Integer extrafoodNormal = dashboardManager.getExtraCount(bookings, ExtraType.FOOD_NORMAL);
        Integer extrafoodVegan = dashboardManager.getExtraCount(bookings, ExtraType.FOOD_VEGAN);
        Integer extrafoodVegetarian = dashboardManager.getExtraCount(bookings, ExtraType.FOOD_VEGETARIAN);
        Integer extraLegroom = dashboardManager.getExtraCount(bookings, ExtraType.LEGROOM);
        Integer extraLuggage = dashboardManager.getExtraCount(bookings, ExtraType.LUGGAGE);

        // Daten für das Pie-Chart
        PieChart.Data[] pieChartData = {
                new PieChart.Data("foodMeat", extrafoodNormal),
                new PieChart.Data("foodVegan", extrafoodVegan),
                new PieChart.Data("foodVegetarian", extrafoodVegetarian),
                new PieChart.Data("extraLegroom", extraLegroom),
                new PieChart.Data("extraLuggage", extraLuggage)
        };

        // Pie-Chart erstellen und Daten hinzufügen
        extraPieChart.getData().addAll(Arrays.asList(pieChartData));
        Integer countBookings = bookings.size();
        bookingsFoundLabel.setText(String.valueOf(countBookings) + " bookings were found.");

        // Pie-Chart anzeigen
        extraPieChart.setVisible(true);
        bookingsFoundLabel.setVisible(true);
    }

    public void clearPieChart(){
        extraPieChart.getData().clear();
        bookingsFoundLabel.setVisible(false);
    }


}



