package gui;

import businesslogic.*;
import datarecords.User;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import persistence.Persistence;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(ApplicationExtension.class)
class LoginControllerTest {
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
    void testLogin() {
        FxRobot robot = new FxRobot();

        robot
                .clickOn("#inputEmployeeID")
                .write("1")
                .clickOn("#buttonLogin");

        verify(authenticationManager, never()).login(any());

        robot
                .doubleClickOn("#inputEmployeeID")
                .type(KeyCode.BACK_SPACE)
                .clickOn("#inputEmployeePassword")
                .write("emp1")
                .clickOn("#buttonLogin");

        verify(authenticationManager, never()).login(any());

        robot
                .clickOn("#inputEmployeeID")
                .write("1")
                .clickOn("#buttonLogin");

        User user = new User(1, "emp1");

        verify(authenticationManager).login(user);
    }
}