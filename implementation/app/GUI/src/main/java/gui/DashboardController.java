package gui;


import businesslogic.DashboardManager;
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
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.function.Supplier;

public class DashboardController implements Initializable {


    private final Supplier<SceneManager> sceneManagerSupplier;

    private final DashboardManager dashboardManager;

    @FXML
    private Button backToMenuButton;

    @FXML
    private Label OccupationPercentageLabel;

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

        SalesVolumeLabel = new Label();
        SalesVolumeLabel.setText(Double.toString(dashboardManager.getAllBookingsSalesValue()));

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

        String start = lineChartStart.getValue().toString();
        String end = lineChartEnd.getValue().toString();

        XYChart.Series series = new XYChart.Series();
        series.getData().add(new XYChart.Data<>(start, 1));
        series.getData().add(new XYChart.Data<>(end, 5));


        salesLineChart.getData().add(series);

    }

    public void clearLineChart() {
        salesLineChart.getData().clear();
    }


}



