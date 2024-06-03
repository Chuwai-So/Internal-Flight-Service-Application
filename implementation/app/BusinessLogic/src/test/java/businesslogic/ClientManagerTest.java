package businesslogic;

import datarecords.Client;
import org.checkerframework.checker.units.qual.C;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import persistence.ClientService;
import persistence.EmployeeService;
import persistence.Persistence;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

public class ClientManagerTest {

    Client cl1 = new Client(1, "gogo", "gaga", LocalDate.of(1000,1,1));
    Client cl2 = new Client(2, "gogo", "baba", LocalDate.of(1000,1,1));
    Client cl3 = new Client(3, "lolo", "gaga", LocalDate.of(1000,1,1));
    Client cl4 = new Client(4, "lolo", "lala", LocalDate.of(1000,1,1));

     List<Client> dummies = Arrays.asList(cl1,cl2,cl3,cl4);

     ClientManager manager;

    @Mock
     BusinessLogic businessLogic;

  @Mock
  Persistence persistence;

    @Mock
     ClientService clientService;



    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        when(businessLogic.getPersistence()).thenReturn(persistence);
        when(persistence.getClientService()).thenReturn(clientService);
        when(clientService.getAllClient()).thenReturn(dummies);
        manager = new ClientManager(businessLogic);

    }

    @Test
    public void testGetAllClient() {
        assertThat(manager.getAllClient().size()).isEqualTo(4);
    }

    @Test
    public void testGetByName() {
        List<Client> result = manager.getByName("Gogo");
        assertThat(result.size()).isEqualTo(2);
    }
}
