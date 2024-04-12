package gui;

import businesslogic.BusinessLogic;
import businesslogic.ClientManager;
import businesslogic.EmployeeManager;
import datarecords.Client;
import javafx.stage.Stage;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import java.io.IOException;
import java.time.LocalDate;
import java.time.Month;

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

    @Start
    void start(Stage stage) throws IOException {

        clientManager = mock(ClientManager.class);
        BusinessLogic businessLogic = (BusinessLogic) clientManager;
        new GUIApp(businessLogic).init(false).start(stage);

        employeeManager = mock(EmployeeManager.class);
        BusinessLogic businessLogicEmployee = (BusinessLogic) employeeManager;
        new GUIApp(businessLogic).init(false).start(stage);
    }

    //@Disabled("Think TDD")
    @Test
    void testAddClient(FxRobot robot) {

//        when(clientManager.addClient(anyString(), any()))
//                .thenReturn(new Client(0, "Elon Musk", LocalDate.of(1971, Month.JUNE, 28)));

        when(clientManager.insert(any()))
                .thenReturn(new Client("Elon", "Musk", LocalDate.of(1971, Month.JUNE, 28)));

        ArgumentCaptor<Client> clientCaptor = ArgumentCaptor.forClass(Client.class);

        robot
                .clickOn("#firstName")
                .write("Elon")
                .clickOn("#lastName")
                .write("Musk")
                .clickOn("#dob")
                .write("1971-06-28")
                .clickOn("#saveButton");

        verify(clientManager).add(clientCaptor.capture());

        assertSoftly(softly -> {
            softly.assertThat(clientCaptor.getValue().firstname).isEqualTo("Elon");
            softly.assertThat(clientCaptor.getValue().lastname).isEqualTo("Musk");
            softly.assertThat(clientCaptor.getValue().birthdate).isEqualTo(LocalDate.of(1971, Month.JUNE, 28));
        });
    }

    @Test
    void testLogin(FxRobot robot) {
        robot
                .clickOn("#loginInputUsername")
                .write("Username")
                .clickOn("#loginInputPassword")
                .write("Password")
                .clickOn("#loginSubmitButton");
    }
}
