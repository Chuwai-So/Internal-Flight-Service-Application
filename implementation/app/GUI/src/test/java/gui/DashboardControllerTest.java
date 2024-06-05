package gui;

import businesslogic.*;
import datarecords.Booking;
import datarecords.DiscountIndividual;
import datarecords.User;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import org.junit.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import persistence.Persistence;

import java.io.IOException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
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
    DashboardManager dashboardManager;

    BusinessLogic businessLogic;

    List<Booking> bookings = new ArrayList<>();

    @BeforeEach
    void setUp() {
        DiscountIndividual discountIndividual = null;
        ZonedDateTime created1 = ZonedDateTime.of(2024, 6, 1, 0, 0, 0, 0, ZoneId.of("Europe/Berlin"));
        ZonedDateTime created2 = ZonedDateTime.of(2024, 6, 3, 0, 0, 0, 0, ZoneId.of("Europe/Berlin"));
        Booking booking1 = new Booking(1, 100.0, discountIndividual, created1);
        Booking booking2 = new Booking(2, 200.0, discountIndividual, created2);
        bookings.add(booking1);
        bookings.add(booking2);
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

        new GUIApp(businessLogic).init("login").start(stage);
    }


    @ParameterizedTest
    @CsvSource({
            "2024-06-01T00:00+02:00[Europe/Berlin], 2024-06-02T00:00+02:00[Europe/Berlin]"
    })
    void testOverallDataMethods(String start, String end) {
        when(businessLogic.getDashboardManager().getAllBookingsCount()).thenReturn(50);
        when(businessLogic.getDashboardManager().getAllBookingsSalesVolume()).thenReturn(1000.0);
//        ZonedDateTime zonedStart = ZonedDateTime.parse(start);
//        ZonedDateTime zonedEnd = ZonedDateTime.parse(end);
//        when(businessLogic.getDashboardManager().getBookingsInTimeframe(zonedStart, zonedEnd)).thenReturn(bookings);
//        when(businessLogic.getDashboardManager().dpgSalesVolumePerDay(bookings, zonedStart, 0)).thenReturn(100.0);
//        when(businessLogic.getDashboardManager().dpgSalesVolumePerDay(bookings, zonedEnd, 0)).thenReturn(200.0);
//        when(businessLogic.getDashboardManager().dpgBookingCountPerDay(bookings, zonedStart)).thenReturn(1);
//        when(businessLogic.getDashboardManager().dpgBookingCountPerDay(bookings, zonedEnd)).thenReturn(1);

        FxRobot robot = new FxRobot();

        robot
                .clickOn("#inputEmployeeID")
                .write("5");
        robot
                .clickOn("#inputEmployeePassword")
                .write("emp5")
                .clickOn("#buttonLogin");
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

        robot
                .clickOn("#SalesVolumeTab");

        assertThat(((CheckBox) robot.lookup("#salesValueDivider1000").query()).isSelected()).isFalse();
        assertThat(((CheckBox) robot.lookup("#salesValueDivider100").query()).isSelected()).isFalse();

//        robot
//                .clickOn("#lineChartStart")
//                .write("01.06.2024")
//                .clickOn("#lineChartEnd")
//                .write("06.06.2024")
//                .clickOn("#UpdateLineChart");


    }

    @Test
    void testOverallDataMethods() {
        when(businessLogic.getDashboardManager().getAllBookingsCount()).thenReturn(50);
        when(businessLogic.getDashboardManager().getAllBookingsSalesVolume()).thenReturn(1000.0);

        FxRobot robot = new FxRobot();

        robot
                .clickOn("#inputEmployeeID")
                .write("5");
        robot
                .clickOn("#inputEmployeePassword")
                .write("emp5")
                .clickOn("#buttonLogin");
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

        robot
                .clickOn("#SalesVolumeTab");

        assertThat(((CheckBox) robot.lookup("#salesValueDivider1000").query()).isSelected()).isFalse();
        assertThat(((CheckBox) robot.lookup("#salesValueDivider100").query()).isSelected()).isFalse();
        
    }


}