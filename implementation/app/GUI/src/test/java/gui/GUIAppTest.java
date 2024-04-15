package gui;

import businesslogic.BusinessLogic;
import businesslogic.BusinessLogicFactory;
import businesslogic.ClientManager;
import businesslogic.EmployeeManager;
import datarecords.Client;
import datarecords.Employee;
import datarecords.EmployeeRole;
import javafx.stage.Stage;
import org.junit.jupiter.api.MethodOrderer;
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
import java.time.LocalDate;
import java.time.Month;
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


    @Start
    void start(Stage stage) throws IOException {
        clientManager = mock(ClientManager.class);
        employeeManager = mock(EmployeeManager.class);

        BusinessLogic businessLogic1 = BusinessLogicFactory.getFakeImplementation(persistence, clientManager, employeeManager);
        new GUIApp(businessLogic1).init(false).start(stage);
    }


    @Test
    void testAddEmployeeWithTwoRoles(FxRobot robot) {

        List<EmployeeRole> roles = new ArrayList<>();
        roles.add(EmployeeRole.AGENT);
        roles.add(EmployeeRole.MANAGER);

        Employee ElonMusk = new Employee("Elon", "Musk", roles);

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
                .write("Elon")
                .clickOn("#inputLastName")
                .write("Musk")
                .clickOn("#inputCheckBoxRoleAgent")
                .clickOn("#inputCheckBoxRoleManager")
                .clickOn("#createButton");


        verify(employeeManager).insert(employeeCaptor.capture());

        assertSoftly(softly -> {
            softly.assertThat(employeeCaptor.getValue().firstname).isEqualTo("Elon");
            softly.assertThat(employeeCaptor.getValue().lastname).isEqualTo("Musk");
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

    @ParameterizedTest
    @CsvSource({
            "Elon,Musk is Sales,#inputCheckBoxRoleSales",
            "Elon,Musk is Manager,#inputCheckBoxRoleManager",
            "Elon,Musk is Admin,#inputCheckBoxRoleAdmin",
            "Elon,Musk is Agent,#inputCheckBoxRoleAgent"


    })
    void testAddEmployee(String fName, String lName, String role) {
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
        Employee ElonMusk = new Employee("Elon", "Musk", roles);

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
                .clickOn(role)
                .clickOn("#createButton");


        // assert
        verify(employeeManager).insert(employeeCaptor.capture());

        assertSoftly(softly -> {
            softly.assertThat(employeeCaptor.getValue().firstname).isEqualTo(fName);
            softly.assertThat(employeeCaptor.getValue().lastname).isEqualTo(lName);
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

    @Test
    void testEditEmployeeWithTwoRoles(FxRobot robot) {
        //setup
        List<EmployeeRole> roles = new ArrayList<>();
        roles.add(EmployeeRole.AGENT);
        Employee ElonMusk = new Employee("Elon", "Musk", roles);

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
                .clickOn("#resetButton")
                .clickOn("#inputNewFirstName")
                .write("i")
                .clickOn("#inputNewLastName")
                .write("i")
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
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

    @ParameterizedTest
    @CsvSource({
            "s,s,#inputCheckBoxNewRoleSales",
            "m,m,#inputCheckBoxNewRoleManager",
            "a,a,#inputCheckBoxNewRoleAdmin",
            "a,a,#inputCheckBoxNewRoleAgent"

    })
    void testEditEmployee(String newfName, String newlName, String role) {
        //setup
        FxRobot robot = new FxRobot();
        List<EmployeeRole> roles = new ArrayList<>();
        roles.add(EmployeeRole.AGENT);
        Employee ElonMusk = new Employee("Elon", "Musk", roles);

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
                .clickOn("#resetButton")
                .clickOn("#inputNewFirstName")
                .write(newfName)
                .clickOn("#inputNewLastName")
                .write(newlName)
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
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }
}





