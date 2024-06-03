package gui;

import businesslogic.*;
import datarecords.Employee;
import datarecords.EmployeeRole;
import javafx.scene.control.CheckBox;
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
class EmployeeManagerEditControllerTest {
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
    DashboardManager dashboardManager;
    FinanceManager financeManager;
    BookingManager bookingManager;
    TicketManager ticketManager;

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
        dashboardManager = mock(DashboardManager.class);
        financeManager = mock(FinanceManager.class);
        bookingManager = mock(BookingManager.class);
        ticketManager = mock(TicketManager.class);

        employeeManager.selected = selected;

        businessLogic = BusinessLogicFactory.getFakeImplementation(persistence, authenticationManager, clientManager, employeeManager, routeManager, flightManager, airportManager, dashboardManager, financeManager, bookingManager, ticketManager);

        new GUIApp(businessLogic).init("employeeManagerEdit").start(stage);
    }

    List<Employee> sampleEmployees = Lists.newArrayList(List.of(
            new Employee(1, "John", "Doe", List.of(EmployeeRole.AGENT)),
            new Employee(2, "Jane", "Doe", List.of(EmployeeRole.SALES)),
            new Employee(3, "John", "Smith", List.of(EmployeeRole.MANAGER)),
            new Employee(4, "Jane", "Smith", List.of(EmployeeRole.ADMIN))
    ));

    Employee selected = sampleEmployees.getFirst();

    @Test
    void testReset() {
        doReturn(sampleEmployees).when(employeeManager).employees();

        FxRobot robot = new FxRobot();

        assertThat(robot.lookup("#inputFirstName").queryTextInputControl().getText()).isEqualTo(selected.firstname);
        assertThat(robot.lookup("#inputLastName").queryTextInputControl().getText()).isEqualTo(selected.lastname);
        assertThat(robot.lookup("#inputPassword").queryTextInputControl().getText()).isEqualTo("");
        assertThat(((CheckBox) robot.lookup("#inputRoleAgent").query()).isSelected()).isTrue();
        assertThat(((CheckBox) robot.lookup("#inputRoleSales").query()).isSelected()).isFalse();
        assertThat(((CheckBox) robot.lookup("#inputRoleManager").query()).isSelected()).isFalse();
        assertThat(((CheckBox) robot.lookup("#inputRoleAdmin").query()).isSelected()).isFalse();

        robot
                .doubleClickOn("#inputFirstName")
                .write("Jane")
                .doubleClickOn("#inputLastName")
                .write("Smith")
                .clickOn("#inputPassword")
                .write("123456")
                .clickOn("#inputRoleSales")
                .clickOn("#inputRoleManager")
                .clickOn("#inputRoleAdmin");

        assertThat(robot.lookup("#inputFirstName").queryTextInputControl().getText()).isEqualTo("Jane");
        assertThat(robot.lookup("#inputLastName").queryTextInputControl().getText()).isEqualTo("Smith");
        assertThat(robot.lookup("#inputPassword").queryTextInputControl().getText()).isEqualTo("123456");
        assertThat(((CheckBox) robot.lookup("#inputRoleAgent").query()).isSelected()).isTrue();
        assertThat(((CheckBox) robot.lookup("#inputRoleSales").query()).isSelected()).isTrue();
        assertThat(((CheckBox) robot.lookup("#inputRoleManager").query()).isSelected()).isTrue();
        assertThat(((CheckBox) robot.lookup("#inputRoleAdmin").query()).isSelected()).isTrue();

        robot.clickOn("#buttonReset");

        assertThat(robot.lookup("#inputFirstName").queryTextInputControl().getText()).isEqualTo(selected.firstname);
        assertThat(robot.lookup("#inputLastName").queryTextInputControl().getText()).isEqualTo(selected.lastname);
        assertThat(robot.lookup("#inputPassword").queryTextInputControl().getText()).isEqualTo("");
        assertThat(((CheckBox) robot.lookup("#inputRoleAgent").query()).isSelected()).isTrue();
        assertThat(((CheckBox) robot.lookup("#inputRoleSales").query()).isSelected()).isFalse();
        assertThat(((CheckBox) robot.lookup("#inputRoleManager").query()).isSelected()).isFalse();
        assertThat(((CheckBox) robot.lookup("#inputRoleAdmin").query()).isSelected()).isFalse();
    }

    @Test
    void testSave() {
        doReturn(sampleEmployees).when(employeeManager).employees();

        FxRobot robot = new FxRobot();

        assertThat(robot.lookup("#inputFirstName").queryTextInputControl().getText()).isEqualTo(selected.firstname);
        assertThat(robot.lookup("#inputLastName").queryTextInputControl().getText()).isEqualTo(selected.lastname);
        assertThat(robot.lookup("#inputPassword").queryTextInputControl().getText()).isEqualTo("");
        assertThat(((CheckBox) robot.lookup("#inputRoleAgent").query()).isSelected()).isTrue();
        assertThat(((CheckBox) robot.lookup("#inputRoleSales").query()).isSelected()).isFalse();
        assertThat(((CheckBox) robot.lookup("#inputRoleManager").query()).isSelected()).isFalse();
        assertThat(((CheckBox) robot.lookup("#inputRoleAdmin").query()).isSelected()).isFalse();

        robot
                .doubleClickOn("#inputFirstName")
                .write("Jane")
                .doubleClickOn("#inputLastName")
                .write("Smith")
                .clickOn("#inputPassword")
                .write("123456")
                .clickOn("#inputRoleSales")
                .clickOn("#inputRoleAdmin")
                .clickOn("#buttonSave");

        Employee employee = new Employee(selected.id, "Jane", "Smith", List.of(EmployeeRole.AGENT, EmployeeRole.SALES, EmployeeRole.ADMIN));
        verify(employeeManager).update(employee, "123456");
    }
}