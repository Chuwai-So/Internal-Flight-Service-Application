package gui;


import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.control.DatePicker;

public class DashboardController {

    @FXML
    private DatePicker dashboardEnd;

    @FXML
    private DatePicker dashboardStart;

    @FXML
    private LineChart<?, ?> salesLineChart;

}


