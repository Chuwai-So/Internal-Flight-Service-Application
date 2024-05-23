package persistence;


import datarecords.Client;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

public class ClientServiceImplTest {

    static Persistence persistence;

    @BeforeAll
    static void setUp() {
        persistence = PersistenceFactory.getImplementation();
    }

    @Test
    public void testForAllClient() {
        System.out.println(persistence.getClientService().getAllClient());
    }

}
