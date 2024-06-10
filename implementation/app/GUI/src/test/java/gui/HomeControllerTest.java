package gui;

import businesslogic.*;
import datarecords.Employee;
import datarecords.EmployeeRole;
import javafx.stage.Stage;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import persistence.Persistence;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(ApplicationExtension.class)
class HomeControllerTest {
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

    public void start(Stage stage) throws IOException {
        new GUIApp(businessLogic).init("home").start(stage);
    }

    public void init(Stage stage) throws IOException {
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
    }


    @Nested
    class TestAgentAccess {
        @Start
        void start_(Stage stage) throws IOException {
            init(stage);
            doReturn(new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT))).when(authenticationManager).employee();
            start(stage);
        }

        @Test
        void testAgentAccess() {
            FxRobot robot = new FxRobot();

            SoftAssertions softly = new SoftAssertions();
            softly.assertThat(robot.lookup("#routeEmployeeManager").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeBookingMenu").queryButton().isDisabled()).isFalse();
            softly.assertThat(robot.lookup("#routeDashboard").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeFinance").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeCustomers").queryButton().isDisabled()).isFalse();
            softly.assertThat(robot.lookup("#routeLogin").queryButton().isDisabled()).isFalse();
            softly.assertAll();
        }
    }

    @Nested
    class TestSalesAccess {
        @Start
        void start_(Stage stage) throws IOException {
            init(stage);
            doReturn(new Employee(1, "John", "Doe", List.of(EmployeeRole.SALES))).when(authenticationManager).employee();
            start(stage);
        }

        @Test
        void testSalesAccess() {
            FxRobot robot = new FxRobot();

            SoftAssertions softly = new SoftAssertions();
            softly.assertThat(robot.lookup("#routeEmployeeManager").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeBookingMenu").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeDashboard").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeFinance").queryButton().isDisabled()).isFalse();
            softly.assertThat(robot.lookup("#routeCustomers").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeLogin").queryButton().isDisabled()).isFalse();
            softly.assertAll();
        }
    }

    @Nested
    class TestManagerAccess {
        @Start
        void start_(Stage stage) throws IOException {
            init(stage);
            doReturn(new Employee(1, "John", "Doe", List.of(EmployeeRole.MANAGER))).when(authenticationManager).employee();
            start(stage);
        }

        @Test
        void testManagerAccess() {
            FxRobot robot = new FxRobot();

            SoftAssertions softly = new SoftAssertions();
            softly.assertThat(robot.lookup("#routeEmployeeManager").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeBookingMenu").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeDashboard").queryButton().isDisabled()).isFalse();
            softly.assertThat(robot.lookup("#routeFinance").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeCustomers").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeLogin").queryButton().isDisabled()).isFalse();
            softly.assertAll();
        }
    }

    @Nested
    class TestAdminAccess {
        @Start
        void start_(Stage stage) throws IOException {
            init(stage);
            doReturn(new Employee(1, "John", "Doe", List.of(EmployeeRole.ADMIN))).when(authenticationManager).employee();
            start(stage);
        }

        @Test
        void testAdminAccess() {
            FxRobot robot = new FxRobot();

            SoftAssertions softly = new SoftAssertions();
            softly.assertThat(robot.lookup("#routeEmployeeManager").queryButton().isDisabled()).isFalse();
            softly.assertThat(robot.lookup("#routeBookingMenu").queryButton().isDisabled()).isFalse();
            softly.assertThat(robot.lookup("#routeDashboard").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeFinance").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeCustomers").queryButton().isDisabled()).isTrue();
            softly.assertThat(robot.lookup("#routeLogin").queryButton().isDisabled()).isFalse();
            softly.assertAll();
        }
    }

    @Nested
    class TestLogOut {
        @Start
        void start_(Stage stage) throws IOException {
            init(stage);
            doReturn(new Employee(1, "John", "Doe", List.of(EmployeeRole.ADMIN))).when(authenticationManager).employee();
            start(stage);
        }

        @Test
        void testLogOut() {
            FxRobot robot = new FxRobot();

            assertThat(robot.lookup("#routeEmployeeManager").queryButton().isDisabled()).isFalse();

            robot.clickOn("#routeLogin");

            verify(authenticationManager).logout();
        }
    }
}