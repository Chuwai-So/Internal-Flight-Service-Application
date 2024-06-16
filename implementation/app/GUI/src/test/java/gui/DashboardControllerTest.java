
package gui;

import businesslogic.*;
import datarecords.Booking;
import datarecords.DiscountIndividual;
import datarecords.ExtraType;
import javafx.collections.ObservableList;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.testfx.util.WaitForAsyncUtils;
import persistence.Persistence;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(ApplicationExtension.class)
class DashboardControllerTest {
    static {
        if (Boolean.getBoolean("SERVER")) {
            System.setProperty("java.awt.headless", "true");
            System.setProperty("testfx.robot", "glass");
            System.setProperty("testfx.headless", "true");
            System.setProperty("prism.order", "sw");
            System.setProperty("prism.text", "t2k");
            System.setProperty("glass.platform", "Monocle");
            System.setProperty("monocle.platform", "Headless");
        }
    }

    Persistence persistence;

    AirportManager airportManager;
    AuthenticationManager authenticationManager;
    ClientManager clientManager;
    EmployeeManager employeeManager;
    FlightManager flightManager;
    RouteManager routeManager;
    BookingManager bookingManager;
    TicketManager ticketManager;
    FinanceManager financeManager;
    @Mock
    DashboardManager dashboardManager;

    BusinessLogic businessLogic;
    List<Booking> bookings = new ArrayList<>();
    ZonedDateTime zonedEnd;
    ZonedDateTime zonedStart;
    LocalDate localStart;
    LocalDate localEnd;


    @BeforeEach
    void setUp() {
        String start = "2024-06-01";
        String end = "2024-06-02";
        DiscountIndividual discountIndividual = null;
        ZonedDateTime created1 = ZonedDateTime.of(2024, 6, 1, 0, 0, 0, 0, ZoneId.systemDefault());
        ZonedDateTime created2 = ZonedDateTime.of(2024, 6, 2, 0, 0, 0, 0, ZoneId.systemDefault());
        Booking booking1 = new Booking(1, 100.0, discountIndividual, created1);
        Booking booking2 = new Booking(2, 200.0, discountIndividual, created2);
        bookings.add(booking1);
        bookings.add(booking2);

        localStart = LocalDate.parse(start);
        localEnd = LocalDate.parse(end);


        zonedStart = ZonedDateTime.of(localStart, LocalTime.now(), ZoneId.systemDefault());
        zonedEnd = ZonedDateTime.of(localEnd, LocalTime.now(), ZoneId.systemDefault());

        List<ZonedDateTime> dates = new ArrayList<>();
        dates.add(zonedStart);
        dates.add(zonedEnd);


        when(dashboardManager.getBookingsInTimeframe(zonedStart, zonedEnd)).thenReturn(bookings);
        when(dashboardManager.getAllBookingsSalesVolume()).thenReturn(300.0);
        when(dashboardManager.getAllBookingsCount()).thenReturn(2);
        when(dashboardManager.dpgBookingCountPerDay(bookings, zonedStart)).thenReturn(1);
        when(dashboardManager.dpgBookingCountPerDay(bookings, zonedEnd)).thenReturn(1);
        when(dashboardManager.dpgSalesVolumePerDay(bookings, zonedStart, 100)).thenReturn(100.0);
        when(dashboardManager.dpgSalesVolumePerDay(bookings, zonedEnd, 100)).thenReturn(200.0);
        when(dashboardManager.dpgSalesVolumePerDay(bookings, zonedStart, 1000)).thenReturn(100.0);
        when(dashboardManager.dpgSalesVolumePerDay(bookings, zonedEnd, 1000)).thenReturn(200.0);
        when(dashboardManager.getDaysInBetweenBoundaries(zonedStart, zonedEnd)).thenReturn(dates);
        when(dashboardManager.formatZonedDateTime(zonedStart)).thenReturn("2024-06-01");
        when(dashboardManager.formatZonedDateTime(zonedEnd)).thenReturn("2024-06-02");
        when(dashboardManager.getExtraCount(bookings, ExtraType.FOOD_VEGETARIAN)).thenReturn(5);
        when(dashboardManager.dateConverter(LocalDate.parse("2024-06-01"), LocalDate.parse("2024-06-02"))).thenReturn(dates);
    }

    @Start
    void start(Stage stage) throws IOException {
        persistence = mock(Persistence.class);

        airportManager = mock(AirportManager.class);
        authenticationManager = mock(AuthenticationManager.class);
        clientManager = mock(ClientManager.class);
        employeeManager = mock(EmployeeManager.class);
        flightManager = mock(FlightManager.class);
        routeManager = mock(RouteManager.class);
        bookingManager = mock(BookingManager.class);
        ticketManager = mock(TicketManager.class);
        financeManager = mock(FinanceManager.class);
        dashboardManager = mock(DashboardManager.class);

        businessLogic = BusinessLogicFactory.getFakeImplementation(persistence, authenticationManager, clientManager, employeeManager, routeManager, flightManager, airportManager, dashboardManager, financeManager, bookingManager, ticketManager);

        new GUIApp(businessLogic).init("dashboard").start(stage);
    }

    @Test
    void testOverviewLabel() {
        when(businessLogic.getDashboardManager().getAllBookingsCount()).thenReturn(50);
        when(businessLogic.getDashboardManager().getAllBookingsSalesVolume()).thenReturn(1000.0);

        FxRobot robot = new FxRobot();

        robot
                .clickOn("#backToMenuButton");

        switch ("gui.HomeController") {
            case "gui.HomeController" -> {
            }
        }
        robot
                .clickOn("#routeDashboard");

        switch ("gui.DashboardController") {
            case "gui.DashboardController" -> {
            }
        }

        assertThat(robot.lookup("#SalesVolumeLabel").queryLabeled().getText()).isEqualTo("1000.0€");
        assertThat(robot.lookup("#BookingCountLabel").queryLabeled().getText()).isEqualTo("50");

    }

    @Test
    void testLineChartMenuAtSetUp() {

        FxRobot robot = new FxRobot();

        robot.clickOn("#SalesVolumeTab");

        assertThat(((CheckBox) robot.lookup("#salesValueDivider1000").query()).isSelected()).isFalse();
        assertThat(((CheckBox) robot.lookup("#salesValueDivider100").query()).isSelected()).isFalse();
        DatePicker datePickerStart = robot.lookup("#lineChartStart").query();
        assertThat(datePickerStart.getAccessibleText()).isNull();
        DatePicker datePickerEnd = robot.lookup("#lineChartEnd").query();
        assertThat(datePickerEnd.getAccessibleText()).isNull();
        Label label = robot.lookup("#errorLabelLineChart").query();
        assertThat(label.getText()).isEqualTo("Label");

    }

    @ParameterizedTest
    @CsvSource({
            "100",
            "1000"
    })
    void testLineChart(String divider) {

        FxRobot robot = new FxRobot();

        robot.clickOn("#SalesVolumeTab")
                .clickOn("#lineChartStart")
                .write("01.06.2024")
                .clickOn("#lineChartEnd")
                .write("02.06.2024")
                .clickOn("#salesValueDivider" + divider)
                .clickOn("#UpdateLineChart");

        WaitForAsyncUtils.waitForFxEvents();

        assertThat(((CheckBox) robot.lookup("#salesValueDivider" + divider).query()).isSelected()).isTrue();
        verify(dashboardManager).getBookingsInTimeframe(zonedStart, zonedEnd);
        verify(dashboardManager).dpgSalesVolumePerDay(bookings, zonedStart, Integer.parseInt(divider));
        verify(dashboardManager).dpgSalesVolumePerDay(bookings, zonedEnd, Integer.parseInt(divider));
        verify(dashboardManager).dpgBookingCountPerDay(bookings, zonedStart);
        verify(dashboardManager).dpgBookingCountPerDay(bookings, zonedEnd);


        //Get LineChart Data
        LineChart<String, Number> lineChart = robot.lookup("#salesLineChart").query();
        ObservableList<XYChart.Series<String, Number>> chartData = lineChart.getData();
        assertEquals(2, chartData.size());

        //Get DataPoint1 for Count Series and assert their correctness
        XYChart.Series<String, Number> seriesDays = chartData.getFirst();
        ObservableList<XYChart.Data<String, Number>> seriesData1 = seriesDays.getData();
        XYChart.Data<String, Number> dataPoint1 = seriesData1.getFirst();
        assertThat(dataPoint1.getXValue()).isEqualTo("2024-06-01");
        assertThat(dataPoint1.getYValue()).isEqualTo(1);

        //Get DataPoint2 for Sales Series and assert their correctness
        XYChart.Series<String, Number> seriesSales = chartData.getLast();
        ObservableList<XYChart.Data<String, Number>> seriesData2 = seriesSales.getData();
        XYChart.Data<String, Number> dataPoint2 = seriesData2.getFirst();
        assertThat(dataPoint2.getXValue()).isEqualTo("2024-06-01");
        assertThat(dataPoint2.getYValue()).isEqualTo(100.0);
    }

    @Test
    void testLineChartNoDates(FxRobot robot) {

        robot.clickOn("#SalesVolumeTab")
                .clickOn("#lineChartStart")
                .write("01.06.2024")
                .clickOn("#UpdateLineChart");

        assertThatThrownBy(() -> robot.clickOn("#UpdateLineChart")).isInstanceOf(RuntimeException.class);


    }

    @Test
    void testPieChartNoDates(FxRobot robot) {

        robot.clickOn("#UpgradeKPITab")
                .clickOn("#pieChartStart")
                .write("01.06.2024")
                .clickOn("#UpdatePieChart");

        assertThatThrownBy(() -> robot.clickOn("#UpdatePieChart")).isInstanceOf(RuntimeException.class);


    }


   @Test
   void testPieChart() {

        FxRobot robot = new FxRobot();

        robot.clickOn("#UpgradeKPITab")
                .clickOn("#pieChartStart")
                .write("01.06.2024")
                .clickOn("#pieChartEnd")
                .write("02.06.2024")
                .clickOn("#UpdatePieChart");

        WaitForAsyncUtils.waitForFxEvents();


        verify(dashboardManager).getBookingsInTimeframe(zonedStart, zonedEnd);
        verify(dashboardManager).getExtraCount(bookings,ExtraType.FOOD_VEGETARIAN);


        //Get PieChart Data
       PieChart pieChart = robot.lookup("#extraPieChart").query();
       ObservableList<PieChart.Data> pieChartData = pieChart.getData();
       assertThat(pieChartData).hasSize(5);
    }


}









