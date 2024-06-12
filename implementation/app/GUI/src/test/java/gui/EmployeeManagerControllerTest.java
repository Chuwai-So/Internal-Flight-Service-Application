package gui;

import businesslogic.*;
import datarecords.Employee;
import datarecords.EmployeeRole;
import javafx.scene.Node;
import javafx.scene.control.TableView;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import org.assertj.core.util.Lists;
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
class EmployeeManagerControllerTest {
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

        new GUIApp(businessLogic).init("employeeManager").start(stage);
    }

    List<Employee> sampleEmployees = Lists.newArrayList(List.of(
            new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT)),
            new Employee(2, "Jane", "Doe", List.of(EmployeeRole.SALES)),
            new Employee(3, "John", "Smith", List.of(EmployeeRole.MANAGER)),
            new Employee(4, "Jane", "Smith", List.of(EmployeeRole.ADMIN))
    ));

    @Test
    void testSearch() {
        doReturn(sampleEmployees).when(employeeManager).employees();
        doReturn(List.of(sampleEmployees.get(0), sampleEmployees.get(2))).when(employeeManager).filter("John");

        FxRobot robot = new FxRobot();

        robot
                .clickOn("#buttonRefresh")
                .clickOn("#inputSearch")
                .write("John")
                .clickOn("#buttonSerach");


        TableView<Employee> tableView = robot.lookup("#tableView").queryTableView();
        assertThat(tableView.getItems()).containsExactlyInAnyOrderElementsOf(List.of(sampleEmployees.get(0), sampleEmployees.get(2)));
    }

    @Test
    void testDelete() {
        doReturn(sampleEmployees).when(employeeManager).employees();

        FxRobot robot = new FxRobot();

        robot.clickOn("#buttonRefresh");

        Node node0 = robot.lookup("#.table-row-cell").nth(0).query();
        robot.clickOn(node0);
        
        robot.press(KeyCode.DOWN);

        Node node1 = robot.lookup("#.table-row-cell").nth(1).query();
        robot.clickOn(node1);

        robot.clickOn("#buttonDelete");

        verify(employeeManager).delete(2);
    }
}