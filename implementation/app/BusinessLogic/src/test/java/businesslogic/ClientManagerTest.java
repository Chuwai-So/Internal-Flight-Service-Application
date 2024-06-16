package businesslogic;

import datarecords.Client;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import persistence.ClientService;
import persistence.Persistence;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.when;

public class ClientManagerTest {

    Client cl1 = new Client(1, "gogo", "gaga", LocalDate.of(1000, 1, 1));
    Client cl2 = new Client(2, "gogo", "baba", LocalDate.of(1000, 1, 1));
    Client cl3 = new Client(3, "lolo", "gaga", LocalDate.of(1000, 1, 1));
    Client cl4 = new Client(4, "lolo", "lala", LocalDate.of(1000, 1, 1));

    List<Client> dummies = Arrays.asList(cl1, cl2, cl3, cl4);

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
    void testRefresh() {
        manager.refresh();
        assertThat(manager.getAllClient()).isEqualTo(dummies);
    }

    @Test
    public void testGetAllClient() {
        assertThat(manager.getAllClient().size()).isEqualTo(4);
    }

    @Test
    public void testGetByName() {
        List<Client> result = manager.getByName("Gogo");
        assertThat(result.size()).isEqualTo(2);
        assertThat(result).contains(cl1, cl2);

        result = manager.getByName("lala");
        assertThat(result.size()).isEqualTo(1);
        assertThat(result).contains(cl4);

    }

    @Test
    void testGetById() {
        Client result = manager.getById(1);
        assertThat(result).isEqualTo(cl1);

        result = manager.getById(4);
        assertThat(result).isEqualTo(cl4);

        result = manager.getById(5);
        assertThat(result).isNull();
    }

    @Test
    void testInsert() {
        Client newClient = new Client(5, "new", "client", LocalDate.of(2000, 1, 1));
        when(clientService.insert(newClient)).thenReturn(newClient);

        assertThatCode(() -> manager.insert(null)).isInstanceOf(IllegalArgumentException.class);

        Client result = manager.insert(newClient);
        assertThat(result).isEqualTo(newClient);
        assertThat(manager.getAllClient()).contains(newClient);
    }

    @Test
    void testUpdateById() {
        Client updatedClient = new Client(1, "updated", "client", LocalDate.of(1000, 1, 1));
        manager.updateById(updatedClient);
        assertThat(manager.getAllClient()).contains(updatedClient);
    }

    @Test
    void testDeleteById() {
        assertThatCode(() -> manager.deleteById(new Client(null, "gogo", "gaga", LocalDate.of(1000, 1, 1)))).isInstanceOf(IllegalArgumentException.class);
        manager.deleteById(cl1);
        assertThat(manager.getAllClient()).doesNotContain(cl1);
    }

    @Test
    void testValidateClient() {
        Client validClient = new Client(6, "valid", "client", LocalDate.of(1990, 1, 1));
        assertThatCode(() -> manager.insert(validClient)).doesNotThrowAnyException();

        Client invalidFirstNameClient = new Client(7, "123", "client", LocalDate.of(1990, 1, 1));
        assertThatThrownBy(() -> manager.insert(invalidFirstNameClient))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("First name must only contain valid letters");

        Client invalidLastNameClient = new Client(8, "valid", "123", LocalDate.of(1990, 1, 1));
        assertThatThrownBy(() -> manager.insert(invalidLastNameClient))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Last name must only contain valid letters");

        Client futureBirthdateClient = new Client(9, "valid", "client", LocalDate.of(3000, 1, 1));
        assertThatThrownBy(() -> manager.insert(futureBirthdateClient))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Birthdate cannot be in the future");
    }


}
