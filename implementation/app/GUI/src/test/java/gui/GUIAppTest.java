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

    //@Disabled("Think TDD")
//    @Test
//    void testAddClient(FxRobot robot) {
//
////        when(clientManager.addClient(anyString(), any()))
////                .thenReturn(new Client(0, "Elon Musk", LocalDate.of(1971, Month.JUNE, 28)));
//
//        when(clientManager.add(any()))
//                .thenReturn(new Client("Elon", "Musk", LocalDate.of(1971, Month.JUNE, 28)));
//
//        ArgumentCaptor<Client> clientCaptor = ArgumentCaptor.forClass(Client.class);
//
//        robot
//                .clickOn("#firstName")
//                .write("Elon")
//                .clickOn("#lastName")
//                .write("Musk")
//                .clickOn("#dob")
//                .write("1971-06-28")
//                .clickOn("#saveButton");
//
//        verify(clientManager).add(clientCaptor.capture());
//
//        assertSoftly(softly -> {
//            softly.assertThat(clientCaptor.getValue().firstname).isEqualTo("Elon");
//            softly.assertThat(clientCaptor.getValue().lastname).isEqualTo("Musk");
//            softly.assertThat(clientCaptor.getValue().birthdate).isEqualTo(LocalDate.of(1971, Month.JUNE, 28));
//        });
//    }


    @Test
    void testAddEmployee(FxRobot robot) {

        List<EmployeeRole> roles = new ArrayList<>();
        roles.add(EmployeeRole.AGENT);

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
                .clickOn("#createButton");


        verify(employeeManager).insert(employeeCaptor.capture());

        assertSoftly(softly -> {
            softly.assertThat(employeeCaptor.getValue().firstname).isEqualTo("Elon");
            softly.assertThat(employeeCaptor.getValue().lastname).isEqualTo("Musk");
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

    @Test
    void testEditEmployee(FxRobot robot) {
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
                .clickOn("#saveButton");


        verify(employeeManager).update(employeeCaptor.capture());
        roles.clear();
        roles.add(EmployeeRole.SALES);
        employeeManager.update(ElonMusk);

        //assert
        assertSoftly(softly -> {
            softly.assertThat(employeeCaptor.getValue().firstname).isEqualTo("Eloni");
            softly.assertThat(employeeCaptor.getValue().lastname).isEqualTo("Muski");
            softly.assertThat(employeeCaptor.getValue().roles).isEqualTo(ElonMusk.roles);
        });
    }

}
