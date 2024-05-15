package gui;


import businesslogic.DashboardManager;
import datarecords.Booking;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.*;
import javafx.scene.control.DatePicker;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.shape.Line;

import java.net.URL;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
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
    private PieChart occupationPieChart;

    @FXML
    private DatePicker pieChartEnd;

    @FXML
    private DatePicker pieChartStart;


    // Line Chart Controlls


    @FXML
    private LineChart<?, ?> salesLineChart;

    @FXML
    private DatePicker lineChartEnd;

    @FXML
    private DatePicker lineChartStart;

    @FXML
    private Button UpdateLineChart;

    @FXML
    private Button clearLineChartButton;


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
        String count = String.valueOf(dashboardManager.getAllBookingsCountSalesValue());
        BookingCountLabel.setText(count);


//        XYChart.Series series = new XYChart.Series();
//        series.getData().add(new XYChart.Data<>("0,00005", 1));
//        series.getData().add(new XYChart.Data<>("2", 5));
//        series.getData().add(new XYChart.Data<>("4", 7));
//        series.getData().add(new XYChart.Data<>("7", 9));
//        series.getData().add(new XYChart.Data<>("8", 22));
//        series.getData().add(new XYChart.Data<>("12", 1));
//
//        salesLineChart.getData().add(series);


    }


    public void updateLineChart() {

        clearLineChart();
//        ZonedDateTime start = ZonedDateTime.from(lineChartStart.getValue());
//        ZonedDateTime end = ZonedDateTime.from(lineChartEnd.getValue());

        // Datumswerte aus den DatePickers abrufen
        LocalDate startDate = lineChartStart.getValue();
        LocalDate endDate = lineChartEnd.getValue();

        // Zeitzone des Systems abrufen
        ZoneId zoneId = ZoneId.systemDefault();

        // Start- und End-Datum in ZonedDateTime-Objekte umwandeln
        ZonedDateTime start = startDate.atStartOfDay(zoneId);
        ZonedDateTime end = endDate.atStartOfDay(zoneId);

        System.out.println(end);
        System.out.println(start);


        List<Booking> bookings = dashboardManager.getBookingsInTimeframe(start,end);
        //get all bookings in the timeframe

        Integer countDays = dashboardManager.getDaysCountInBetweenBoundaries(start, end);
        //get count of days in boundaries

        List<ZonedDateTime> days = dashboardManager.getDaysInBetweenBoundaries(start,end);
        // list with all the dates of the days in the boundaries



        XYChart.Series seriesBookings = new XYChart.Series();
        XYChart.Series seriesSalesValue = new XYChart.Series();


        for (ZonedDateTime zonedDateTime : days){
            int bookingCountForDay = dashboardManager.dpgBookingCountPerDay(bookings, zonedDateTime);
            // Anzahl der Buchungen für diesen Tag erhalten
            seriesBookings.getData().add(new XYChart.Data<>(zonedDateTime, bookingCountForDay));
            // Datenpunkt zum Diagramm hinzufügen
        }

        for (ZonedDateTime zonedDateTime : days){
            Double salesValueForDay = dashboardManager.dpgSalesValuePerDay(bookings, zonedDateTime);
            // Umsatz der Buchungen für diesen Tag erhalten
            seriesBookings.getData().add(new XYChart.Data<>(zonedDateTime, salesValueForDay));
            // Datenpunkt zum Diagramm hinzufügen
        }


//        seriesBookings.getData().add(new XYChart.Data<>(start, 1));
//        seriesBookings.getData().add(new XYChart.Data<>(end, 5));


        salesLineChart.getData().add(seriesBookings);
        salesLineChart.getData().add(seriesSalesValue);

    }

    public void clearLineChart() {
        salesLineChart.getData().clear();
    }


}



