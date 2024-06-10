package gui;


import businesslogic.DashboardManager;
import datarecords.Booking;
import datarecords.ExtraType;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.*;
import javafx.scene.control.*;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URL;
import java.util.ResourceBundle;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Supplier;

public class DashboardController implements Initializable {


    private final Supplier<SceneManager> sceneManagerSupplier;

    private final DashboardManager dashboardManager;

    public Tab UpgradeKPITab;
    public Tab SalesVolumeTab;
    @FXML
    public Label errorLabelLineChart;
    @FXML
    public Label errorLabelPieChart;

    @FXML
    private Label BookingCountLabel;

    @FXML
    private Label SalesVolumeLabel;

    //Pie Chart Controlls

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
    private CheckBox salesValueDivider100;

    @FXML
    private CheckBox salesValueDivider1000;


    public DashboardController(Supplier<SceneManager> sceneManagerSupplier, DashboardManager dashboardManager) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.dashboardManager = dashboardManager;
    }

    public void backToMenu() {
        sceneManagerSupplier.get().changeScene("home");
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        String money = dashboardManager.getAllBookingsSalesVolume() + "€";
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

        errorLabelPieChart.setVisible(false);
        errorLabelLineChart.setVisible(false);
    }


    public void updateLineChart() {

        errorLabelLineChart.setVisible(false);
        clearLineChart();

        //check if salesValue should be divided for better visibility
        double divider = 0.0;
        if (salesValueDivider100.isSelected()) {
            divider = 100.0;
        } else if (salesValueDivider1000.isSelected()) {
            divider = 1000.0;
        }


        if (lineChartStart.getValue() == null || lineChartEnd.getValue() == null) {
            String s = "Start date and/or end date cannot be empty";
            errorLabelLineChart.setText(s);
            errorLabelLineChart.setVisible(true);
            throw new IllegalArgumentException(s);
        } else {

            LocalDate startDate = lineChartStart.getValue();
            LocalDate endDate = lineChartEnd.getValue();
            pieChartStart.setValue(startDate);
            pieChartEnd.setValue(endDate);

            ZonedDateTime start = dashboardManager.dateConverter(startDate, endDate).get(0);
            ZonedDateTime end = dashboardManager.dateConverter(startDate, endDate).get(1);
            List<Booking> bookings = dashboardManager.getBookingsInTimeframe(start, end);
            List<ZonedDateTime> days = dashboardManager.getDaysInBetweenBoundaries(start, end);

            XYChart.Series<String, Number> seriesBookings = new XYChart.Series<>();
            XYChart.Series<String, Number> seriesSalesValue = new XYChart.Series<>();


            for (ZonedDateTime zonedDateTime : days) {
                int bookingCountForDay = dashboardManager.dpgBookingCountPerDay(bookings, zonedDateTime);
                Double salesValueForDay = dashboardManager.dpgSalesVolumePerDay(bookings, zonedDateTime, divider);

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
    }


    public void clearLineChart() {
        salesLineChart.getData().clear();
    }

    public void updatePieChart() {

        errorLabelPieChart.setVisible(false);
        clearPieChart();


        if (pieChartStart.getValue() == null || pieChartEnd.getValue() == null) {
            String s = "Start date and/or end date cannot be empty";
            errorLabelPieChart.setText(s);
            errorLabelPieChart.setVisible(true);
            throw new IllegalArgumentException(s);
        } else {

            LocalDate startDate = pieChartStart.getValue();
            LocalDate endDate = pieChartEnd.getValue();
            lineChartStart.setValue(startDate);
            lineChartEnd.setValue(endDate);

            ZonedDateTime start = dashboardManager.dateConverter(startDate, endDate).get(0);
            ZonedDateTime end = dashboardManager.dateConverter(startDate, endDate).get(1);
            List<Booking> bookings = dashboardManager.getBookingsInTimeframe(start, end);

            Integer extrafoodNormal = dashboardManager.getExtraCount(bookings, ExtraType.FOOD_NORMAL);
            Integer extrafoodVegan = dashboardManager.getExtraCount(bookings, ExtraType.FOOD_VEGAN);
            Integer extrafoodVegetarian = dashboardManager.getExtraCount(bookings, ExtraType.FOOD_VEGETARIAN);
            Integer extraLegroom = dashboardManager.getExtraCount(bookings, ExtraType.LEGROOM);
            Integer extraLuggage = dashboardManager.getExtraCount(bookings, ExtraType.LUGGAGE);

            PieChart.Data[] pieChartData = {
                    new PieChart.Data("foodMeat: " + extrafoodNormal.toString(), extrafoodNormal),
                    new PieChart.Data("foodVegan: " + extrafoodVegan.toString(), extrafoodVegan),
                    new PieChart.Data("foodVegetarian: " + extrafoodVegetarian.toString(), extrafoodVegetarian),
                    new PieChart.Data("extraLegroom: " + extraLegroom.toString(), extraLegroom),
                    new PieChart.Data("extraLuggage: " + extraLuggage.toString(), extraLuggage)
            };


            extraPieChart.getData().addAll(Arrays.asList(pieChartData));
            Integer countBookings = bookings.size();
            bookingsFoundLabel.setText(String.valueOf(countBookings) + " bookings were found.");


            extraPieChart.setVisible(true);
            bookingsFoundLabel.setVisible(true);
        }
    }

    public void clearPieChart() {
        extraPieChart.getData().clear();
        bookingsFoundLabel.setVisible(false);
    }


}



