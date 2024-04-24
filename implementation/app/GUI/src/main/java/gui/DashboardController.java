package gui;


import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.control.DatePicker;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.util.function.Supplier;

public class DashboardController {


    private final Supplier<SceneManager> sceneManagerSupplier;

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

    public DashboardController(Supplier<SceneManager> sceneManagerSupplier) {
        this.sceneManagerSupplier = sceneManagerSupplier;
    }

    @FXML
    public void initialize() {


    }

    public void BackToMenu(){sceneManagerSupplier.get().changeScene("customerView");}




}



