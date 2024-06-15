package gui;

import businesslogic.*;
import javafx.scene.control.CheckBox;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import persistence.Persistence;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(ApplicationExtension.class)
class DashboardControllerInitializeTest {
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

    @Test
    void testNavigation() {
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