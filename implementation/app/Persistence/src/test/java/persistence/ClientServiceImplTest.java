package persistence;


import datarecords.Client;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ClientServiceImplTest {

    static Persistence persistence;

    @BeforeAll
    static void setUp() {
        persistence = PersistenceFactory.getImplementation();
    }

    @Test
    public void testForAllClient() {
        System.out.println(persistence.getClientService().getAllClient());
        Client client = new Client(16, "stupid", "guy", LocalDate.parse("2024-03-05"));
        System.out.println("--------");
        persistence.getClientService().deleteById(client);
        System.out.println(persistence.getClientService().getAllClient());
        //assertThat(persistence.getClientService().getAllClient().size()).isEqualTo(7);
    }

    @Test
    public void testGetByName() {
        List<Client> result = persistence.getClientService().getByName("bobo");
        assertThat(result.size()).isEqualTo(2);
    }

    @Test
    public void testInsertClient() {
       Client client = new Client("gigi", "gogo", LocalDate.parse("1000-01-01"));
       persistence.getClientService().insert(client);
       assertThat(persistence.getClientService().getAllClient().size()).isEqualTo(13);
    }

    @Test
    public void testUpdateClient() {
        Client client = persistence.getClientService().getById(9);
        System.out.println(client);
        Client newClient = new Client(9, "new", "client", LocalDate.parse("1212-12-12"));
        persistence.getClientService().updateById(newClient);
       assertThat(persistence.getClientService().getById(9).firstname).isEqualTo("new");
    }

    @Test
    public void testDeleteById() {
        Client client = new Client(15, "stupid", "guy", LocalDate.parse("2024-03-05"));
        persistence.getClientService().deleteById(client);
       assertThat(persistence.getClientService().getById(15).firstname).isNotEqualTo("stupid");

    }

}
