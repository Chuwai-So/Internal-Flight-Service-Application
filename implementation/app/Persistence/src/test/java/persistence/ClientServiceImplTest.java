package persistence;


import datarecords.Client;
import datarecords.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.assertj.core.api.Assertions.*;

public class ClientServiceImplTest {


    static Persistence persistence;

    @Mock
    private DatabaseProvider databaseProvider;

    @Mock
    private ClientService clientService;

    @InjectMocks
    private ClientServiceImpl clientServiceImpl;
    @Mock
    private PreparedStatement preparedStatement;
    @Mock
    private Connection connection;




    @BeforeEach
    void setUp() {
        persistence = PersistenceFactory.getImplementation();
        persistence.getDatabaseProvider().establishConnectionAuthenticated(new User(1, "emp1"));
    }

    @Test
    void testGetAllClient() {
        persistence.getClientService().getAllClient().forEach(client -> {
            assertThat(client.id).isNotNull();
            assertThat(client.firstname).isNotNull();
            assertThat(client.lastname).isNotNull();
            assertThat(client.birthdate).isNotNull();
        });
    }

    @Test
    void testGetById() {
        assertThat(persistence.getClientService().getById(1).firstname).isEqualTo("Akena");
    }

    @Test
    void testInsert() {
        Client newClient = new Client("new", "client", LocalDate.parse("2000-01-01"));
        persistence.getClientService().insert(newClient);
        List<Client> clients = persistence.getClientService().getByName("new");
        assertThat(clients).usingRecursiveFieldByFieldElementComparatorIgnoringFields("id")
                .contains(newClient);
    }

    @Test
    void testUpdate() {
        Client client = new Client("get", "modify", LocalDate.parse("2000-01-01"));
        persistence.getClientService().insert(client);
        List<Client> clients = persistence.getClientService().getByName("get");
        List<Integer> ids = new ArrayList<>();
        for (Client cl : clients) {
            ids.add(cl.id);
        }
        Client newClient = new Client (ids.getFirst(), "is", "modify", LocalDate.parse("2000-01-01"));
       persistence.getClientService().updateById(newClient);
        List<Client> results = persistence.getClientService().getByName("is");
        assertThat(results).usingRecursiveFieldByFieldElementComparatorIgnoringFields("id").contains(newClient);


    }

    @Test
    void testDelete() {
        Client client = new Client(9, "new", "client", LocalDate.parse("2000-01-01"));
        persistence.getClientService().deleteById(client);
        List<Client> results = persistence.getClientService().getAllClient();
        assertThat(results).doesNotContain(client);
    }





}
