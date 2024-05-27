package gui;

import businesslogic.*;
import datarecords.Employee;
import datarecords.EmployeeRole;
import javafx.stage.Stage;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import persistence.Persistence;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(ApplicationExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class GUIAppTest {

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

    ClientManager clientManager;
    EmployeeManager employeeManager;
    Persistence persistence;
    RouteManager routeManager;
    FlightManager flightManager;
    AirportManager airportManager;
    AuthenticationManager authenticationManager;
    DashboardManager dashboardManager;
    FinanceManager financeManager;


    @Start
    void start(Stage stage) throws IOException {
        clientManager = mock(ClientManager.class);
        employeeManager = mock(EmployeeManager.class);
        routeManager = mock(RouteManager.class);
        flightManager = mock(FlightManager.class);
        airportManager = mock(AirportManager.class);
        dashboardManager = mock(DashboardManager.class);
        authenticationManager = mock(AuthenticationManager.class);
        financeManager = mock(FinanceManager.class);


        BusinessLogic businessLogic1 = BusinessLogicFactory.getFakeImplementation(persistence, authenticationManager, clientManager, employeeManager, routeManager, flightManager, airportManager, dashboardManager, financeManager);
        new GUIApp(businessLogic1).init(false).start(stage);

    }


    @ParameterizedTest
    @CsvSource({
            "Elon,Musk is Sales,#inputCheckBoxRoleSales,password123",
            "Elon,Musk is Manager,#inputCheckBoxRoleManager,password321",
            "Elon,Musk is Admin,#inputCheckBoxRoleAdmin,password007",
            "Elon,Musk is Agent,#inputCheckBoxRoleAgent,password187"
    })
    @Order(1)
    void testAddEmployee(String fName, String lName, String role, String password) {
        // arrange
        FxRobot robot = new FxRobot();
        List<EmployeeRole> roles = new ArrayList<>();

        if (role.equalsIgnoreCase("#inputCheckBoxRoleSales")) {
            roles.add(EmployeeRole.SALES);
        } else if (role.equalsIgnoreCase("#inputCheckBoxRoleAgent")) {
            roles.add(EmployeeRole.AGENT);
        } else if (role.equalsIgnoreCase("#inputCheckBoxRoleAdmin")) {
            roles.add(EmployeeRole.ADMIN);
        } else if (role.equalsIgnoreCase("#inputCheckBoxRoleManager")) {
            roles.add(EmployeeRole.MANAGER);
        }
        Employee ElonMusk = new Employee(fName, lName, roles, password);

        when(employeeManager.insert(any()))
                .thenReturn(ElonMusk);

        ArgumentCaptor<Employee> employeeCaptor = ArgumentCaptor.forClass(Employee.class);

        // act
        robot
                .clickOn("#loginInputUsername")
                .write("Elon")
                .clickOn("#loginInputPassword")
                .write("Musk")
                .clickOn("#loginSubmitButton");

        switch ("gui.ClientController") {
            case "gui.ClientController" -> {
            }
        }
        robot
                .clickOn("#toEmployeeManagerButton");

        switch ("gui.EmployeeManagerMenuController") {
            case "gui.EmployeeManagerMenuController" -> {
            }
        }
        robot

                .clickOn("#createAccountButton");
        switch ("gui.EmployeeController") {
            case "gui.EmployeeController" -> {
            }
        }
        robot
                .clickOn("#inputFirstName")
                .write(fName)
                .clickOn("#inputLastName")
                .write(lName)
                .clickOn("#inputPassword")
                .write(password)
                .clickOn(role)
                .clickOn("#createButton");


        // assert
        verify(employeeManager).insert(employeeCaptor.capture());

        assertSoftly(softly -> {
            softly.assertThat(employeeCaptor.getValue().firstname).isEqualTo(ElonMusk.firstname);
            softly.assertThat(employeeCaptor.getValue().lastname).isEqualTo(ElonMusk.lastname);
            softly.assertThat(employeeCaptor.getValue().password).isEqualTo(ElonMusk.password);
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

    @Test
    @Order(2)
    void testAddEmployeeWithTwoRoles(FxRobot robot) {

        List<EmployeeRole> roles = new ArrayList<>();
        roles.add(EmployeeRole.AGENT);
        roles.add(EmployeeRole.MANAGER);

        Employee ElonMusk = new Employee("Elon", "Musk", roles, "password123");

        when(employeeManager.insert(any()))
                .thenReturn(ElonMusk);

        ArgumentCaptor<Employee> employeeCaptor = ArgumentCaptor.forClass(Employee.class);

        robot
                .clickOn("#loginInputUsername")
                .write("Elon")
                .clickOn("#loginInputPassword")
                .write("Musk")
                .clickOn("#loginSubmitButton");

        switch ("gui.ClientController") {
            case "gui.ClientController" -> {
            }
        }
        robot
                .clickOn("#toEmployeeManagerButton");

        switch ("gui.EmployeeManagerMenuController") {
            case "gui.EmployeeManagerMenuController" -> {
            }
        }
        robot

                .clickOn("#createAccountButton");
        switch ("gui.EmployeeController") {
            case "gui.EmployeeController" -> {
            }
        }
        robot
                .clickOn("#inputFirstName")
                .write(ElonMusk.firstname)
                .clickOn("#inputLastName")
                .write(ElonMusk.lastname)
                .clickOn("#inputPassword")
                .write(ElonMusk.password)
                .clickOn("#inputCheckBoxRoleAgent")
                .clickOn("#inputCheckBoxRoleManager")
                .clickOn("#createButton");


        verify(employeeManager).insert(employeeCaptor.capture());

        assertSoftly(softly -> {
            softly.assertThat(employeeCaptor.getValue().firstname).isEqualTo(ElonMusk.firstname);
            softly.assertThat(employeeCaptor.getValue().lastname).isEqualTo(ElonMusk.lastname);
            softly.assertThat(employeeCaptor.getValue().password).isEqualTo(ElonMusk.password);
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

    @ParameterizedTest
    @CsvSource({
            "s,s,#inputCheckBoxNewRoleSales,2",
            "m,m,#inputCheckBoxNewRoleManager,9",
            "a,a,#inputCheckBoxNewRoleAdmin,5",
            "a,a,#inputCheckBoxNewRoleAgent,4"

    })
    @Order(3)
    void testEditEmployee(String newfName, String newlName, String role, String password) {
        //setup
        FxRobot robot = new FxRobot();
        List<EmployeeRole> roles = new ArrayList<>();
        roles.add(EmployeeRole.AGENT);
        Employee ElonMusk = new Employee("Elon", "Musk", roles, "password123");

        //arrange
        employeeManager.setSelectedEmployee(ElonMusk);
        when(employeeManager.getSelectedEmployee()).thenReturn(ElonMusk);
        ArgumentCaptor<Employee> employeeCaptor = ArgumentCaptor.forClass(Employee.class);

        //act
        robot
                .clickOn("#loginInputUsername")
                .write("Elon")
                .clickOn("#loginInputPassword")
                .write("Musk")
                .clickOn("#loginSubmitButton");

        switch ("gui.ClientController") {
            case "gui.ClientController" -> {
            }
        }
        robot
                .clickOn("#toEmployeeManagerButton");

        switch ("gui.EmployeeManagerMenuController") {
            case "gui.EmployeeManagerMenuController" -> {
            }
        }


        robot

                .clickOn("#editAccountButton");
        switch ("gui.EmployeeController") {
            case "gui.EmployeeController" -> {
            }
        }

        robot

                .clickOn("#inputNewFirstName")
                .write(newfName)
                .clickOn("#inputNewLastName")
                .write(newlName)
                .clickOn("#inputNewPassword")
                .write(password)
                .clickOn("#inputCheckBoxNewRoleAgent")
                .clickOn(role)
                .clickOn("#saveButton");


        verify(employeeManager).update(employeeCaptor.capture());
        roles.clear();
        if (role.equalsIgnoreCase("#inputCheckBoxNewRoleSales")) {
            roles.add(EmployeeRole.SALES);
        } else if (role.equalsIgnoreCase("#inputCheckBoxNewRoleAgent")) {
            roles.add(EmployeeRole.AGENT);
        } else if (role.equalsIgnoreCase("#inputCheckBoxNewRoleAdmin")) {
            roles.add(EmployeeRole.ADMIN);
        } else if (role.equalsIgnoreCase("#inputCheckBoxNewRoleManager")) {
            roles.add(EmployeeRole.MANAGER);
        }
        employeeManager.update(ElonMusk);

        //assert
        assertSoftly(softly -> {
            softly.assertThat(employeeCaptor.getValue().firstname).isEqualTo("Elon" + newfName);
            softly.assertThat(employeeCaptor.getValue().lastname).isEqualTo("Musk" + newlName);
            softly.assertThat(employeeCaptor.getValue().password).isEqualTo("password123" + password);
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

    @Test
    @Order(4)
    void testEditEmployeeWithTwoRoles(FxRobot robot) {
        //setup
        List<EmployeeRole> roles = new ArrayList<>();
        roles.add(EmployeeRole.AGENT);
        Employee ElonMusk = new Employee("Elon", "Musk", roles, "password123");

        //arrange
        employeeManager.setSelectedEmployee(ElonMusk);
        when(employeeManager.getSelectedEmployee()).thenReturn(ElonMusk);
        ArgumentCaptor<Employee> employeeCaptor = ArgumentCaptor.forClass(Employee.class);

        //act
        robot
                .clickOn("#loginInputUsername")
                .write("Elon")
                .clickOn("#loginInputPassword")
                .write("Musk")
                .clickOn("#loginSubmitButton");

        switch ("gui.ClientController") {
            case "gui.ClientController" -> {
            }
        }
        robot
                .clickOn("#toEmployeeManagerButton");

        switch ("gui.EmployeeManagerMenuController") {
            case "gui.EmployeeManagerMenuController" -> {
            }
        }


        robot

                .clickOn("#editAccountButton");
        switch ("gui.EmployeeController") {
            case "gui.EmployeeController" -> {
            }
        }

        robot

                .clickOn("#inputNewFirstName")
                .write("i")
                .clickOn("#inputNewLastName")
                .write("i")
                .clickOn("#inputNewPassword")
                .write("4")
                .clickOn("#inputCheckBoxNewRoleAgent")
                .clickOn("#inputCheckBoxNewRoleSales")
                .clickOn("#inputCheckBoxNewRoleManager")
                .clickOn("#saveButton");


        verify(employeeManager).update(employeeCaptor.capture());
        roles.clear();
        roles.add(EmployeeRole.SALES);
        roles.add(EmployeeRole.MANAGER);
        employeeManager.update(ElonMusk);

        //assert
        assertSoftly(softly -> {
            softly.assertThat(employeeCaptor.getValue().firstname).isEqualTo("Eloni");
            softly.assertThat(employeeCaptor.getValue().lastname).isEqualTo("Muski");
            softly.assertThat(employeeCaptor.getValue().password).isEqualTo("password1234");
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

    @Test
    @Order(5)
    void testEditEmployeeResetButton(FxRobot robot) {
        //setup
        List<EmployeeRole> roles = new ArrayList<>();
        roles.add(EmployeeRole.AGENT);
        Employee ElonMusk = new Employee("Elon", "Musk", roles, "password123");

        //arrange
        employeeManager.setSelectedEmployee(ElonMusk);
        when(employeeManager.getSelectedEmployee()).thenReturn(ElonMusk);
        ArgumentCaptor<Employee> employeeCaptor = ArgumentCaptor.forClass(Employee.class);

        //act
        robot
                .clickOn("#loginInputUsername")
                .write("Elon")
                .clickOn("#loginInputPassword")
                .write("Musk")
                .clickOn("#loginSubmitButton");

        switch ("gui.ClientController") {
            case "gui.ClientController" -> {
            }
        }
        robot
                .clickOn("#toEmployeeManagerButton");

        switch ("gui.EmployeeManagerMenuController") {
            case "gui.EmployeeManagerMenuController" -> {
            }
        }


        robot

                .clickOn("#editAccountButton");
        switch ("gui.EmployeeController") {
            case "gui.EmployeeController" -> {
            }
        }

        robot

                .clickOn("#inputNewFirstName")
                .write("i")
                .clickOn("#inputNewLastName")
                .write("i")
                .clickOn("#inputNewPassword")
                .write("4")
                .clickOn("#inputCheckBoxNewRoleAgent")
                .clickOn("#inputCheckBoxNewRoleSales")
                .clickOn("#inputCheckBoxNewRoleManager")
                .clickOn("#resetButton")
                .clickOn("#saveButton");


        verify(employeeManager).update(employeeCaptor.capture());


        //assert
        assertSoftly(softly -> {
            softly.assertThat(employeeCaptor.getValue().firstname).isEqualTo("Elon");
            softly.assertThat(employeeCaptor.getValue().lastname).isEqualTo("Musk");
            softly.assertThat(employeeCaptor.getValue().password).isEqualTo("password123");
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

    @Test
    @Order(6)
    void testAddEmployeeResetButton(FxRobot robot) {

        List<EmployeeRole> roles = new ArrayList<>();
        roles.add(EmployeeRole.AGENT);
        roles.add(EmployeeRole.MANAGER);

        Employee ElonMusk = new Employee("Elon", "Musk", roles, "password123");

        when(employeeManager.insert(any()))
                .thenReturn(ElonMusk);

        ArgumentCaptor<Employee> employeeCaptor = ArgumentCaptor.forClass(Employee.class);

        robot
                .clickOn("#loginInputUsername")
                .write("Elon")
                .clickOn("#loginInputPassword")
                .write("Musk")
                .clickOn("#loginSubmitButton");

        switch ("gui.ClientController") {
            case "gui.ClientController" -> {
            }
        }
        robot
                .clickOn("#toEmployeeManagerButton");

        switch ("gui.EmployeeManagerMenuController") {
            case "gui.EmployeeManagerMenuController" -> {
            }
        }
        robot

                .clickOn("#createAccountButton");
        switch ("gui.EmployeeController") {
            case "gui.EmployeeController" -> {
            }
        }
        robot
                .clickOn("#inputFirstName")
                .write("Hello")
                .clickOn("#inputLastName")
                .write("World")
                .clickOn("#inputPassword")
                .write("bad password")
                .clickOn("#inputCheckBoxRoleSales")
                .clickOn("#inputCheckBoxRoleAdmin")
                .clickOn("#resetButton")
                .clickOn("#inputFirstName")
                .write(ElonMusk.firstname)
                .clickOn("#inputLastName")
                .write(ElonMusk.lastname)
                .clickOn("#inputPassword")
                .write(ElonMusk.password)
                .clickOn("#inputCheckBoxRoleAgent")
                .clickOn("#inputCheckBoxRoleManager")
                .clickOn("#createButton");


        verify(employeeManager).insert(employeeCaptor.capture());

        assertSoftly(softly -> {
            softly.assertThat(employeeCaptor.getValue().firstname).isEqualTo(ElonMusk.firstname);
            softly.assertThat(employeeCaptor.getValue().lastname).isEqualTo(ElonMusk.lastname);
            softly.assertThat(employeeCaptor.getValue().password).isEqualTo(ElonMusk.password);
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

    @Test
    @Order(7)
    void testAddEmployeeWithMenuNavigation(FxRobot robot) {

        List<EmployeeRole> roles = new ArrayList<>();
        roles.add(EmployeeRole.AGENT);
        roles.add(EmployeeRole.MANAGER);

        Employee ElonMusk = new Employee("Elon", "Musk", roles, "password123");

        when(employeeManager.insert(any()))
                .thenReturn(ElonMusk);

        ArgumentCaptor<Employee> employeeCaptor = ArgumentCaptor.forClass(Employee.class);

        robot
                .clickOn("#loginInputUsername")
                .write("Elon")
                .clickOn("#loginInputPassword")
                .write("Musk")
                .clickOn("#loginSubmitButton");

        switch ("gui.ClientController") {
            case "gui.ClientController" -> {
            }
        }
        robot.clickOn("#backToLogInButton");
        switch ("gui.LoginController") {
            case "gui.LoginController" -> {
            }
        }
        robot
                .clickOn("#loginInputUsername")
                .write("Elon")
                .clickOn("#loginInputPassword")
                .write("Musk")
                .clickOn("#loginSubmitButton");

        switch ("gui.ClientController") {
            case "gui.ClientController" -> {
            }
        }


        robot.clickOn("#toSearchTripsButton");

        switch ("gui.CreateBookingController") {
            case "gui.CreateBookingController" -> {
            }
        }

        robot.clickOn("#backToMenuButton");

        switch ("gui.ClientController") {
            case "gui.ClientController" -> {
            }
        }


        robot.clickOn("#toEmployeeManagerButton");

        switch ("gui.EmployeeManagerMenuController") {
            case "gui.EmployeeManagerMenuController" -> {
            }
        }

        robot.clickOn("#secondaryButton");

        switch ("gui.ClientController") {
            case "gui.ClientController" -> {
            }
        }

        robot.clickOn("#toEmployeeManagerButton");

        switch ("gui.EmployeeManagerMenuController") {
            case "gui.EmployeeManagerMenuController" -> {
            }
        }


        robot.clickOn("#createAccountButton");

        switch ("gui.EmployeeController") {
            case "gui.EmployeeController" -> {
            }
        }

        robot.clickOn("#secondaryButton");

        switch ("gui.EmployeeManagerMenuController") {
            case "gui.EmployeeManagerMenuController" -> {
            }
        }

        robot.clickOn("#createAccountButton");

        switch ("gui.EmployeeController") {
            case "gui.EmployeeController" -> {
            }
        }


        robot
                .clickOn("#inputFirstName")
                .write(ElonMusk.firstname)
                .clickOn("#inputLastName")
                .write(ElonMusk.lastname)
                .clickOn("#inputPassword")
                .write(ElonMusk.password)
                .clickOn("#inputCheckBoxRoleAgent")
                .clickOn("#inputCheckBoxRoleManager");
        // .clickOn("#createButton");

        robot.clickOn("#secondaryButton");

        switch ("gui.EmployeeManagerMenuController") {
            case "gui.EmployeeManagerMenuController" -> {
            }
        }

        robot.clickOn("#createAccountButton");

        switch ("gui.EmployeeController") {
            case "gui.EmployeeController" -> {
            }
        }

        robot
                .clickOn("#inputFirstName")
                .write(ElonMusk.firstname)
                .clickOn("#inputLastName")
                .write(ElonMusk.lastname)
                .clickOn("#inputPassword")
                .write(ElonMusk.password)
                .clickOn("#inputCheckBoxRoleAgent")
                .clickOn("#inputCheckBoxRoleManager")
                .clickOn("#createButton");


        verify(employeeManager).insert(employeeCaptor.capture());

        assertSoftly(softly -> {
            softly.assertThat(employeeCaptor.getValue().firstname).isEqualTo(ElonMusk.firstname);
            softly.assertThat(employeeCaptor.getValue().lastname).isEqualTo(ElonMusk.lastname);
            softly.assertThat(employeeCaptor.getValue().password).isEqualTo(ElonMusk.password);
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

    @Test // test cant test diagrams because of missing database connection
    @Order(8)
    void testDashboardAccess(FxRobot robot) {

        robot
                .clickOn("#loginInputUsername")
                .write("Elon")
                .clickOn("#loginInputPassword")
                .write("Musk")
                .clickOn("#loginSubmitButton");

        switch ("gui.ClientController") {
            case "gui.ClientController" -> {
            }
        }
        robot.clickOn("#toManagementDashboardButton");

        switch ("gui.DashboardController") {
            case "gui.DashboardController" -> {
            }
        }

        robot.clickOn("#SalesVolumeTab")
                .clickOn("#lineChartStart")
                .write("01.05.2024")
                .clickOn("#lineChartEnd")
                .write("31.05.2024")
                .clickOn("#UpgradeKPITab")
                .clickOn("#pieChartStart")
                .write("01.05.2024")
                .clickOn("#pieChartEnd")
                .write("01.05.2024");

    }


}







