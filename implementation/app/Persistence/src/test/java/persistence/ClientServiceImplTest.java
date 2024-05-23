package persistence;


import datarecords.Client;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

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
        assertThat(persistence.getClientService().getAllClient().size()).isEqualTo(7);
    }

    @Test
    public void testGetByName() {
        List<Client> result = persistence.getClientService().getByName("bobo");
        assertThat(result.size()).isEqualTo(2);
    }

}
