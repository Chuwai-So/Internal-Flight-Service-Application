package businesslogic;

import datarecords.Client;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import persistence.Persistence;

import static org.assertj.core.api.Assertions.assertThat;

public class ClientManagerTest {

    static BusinessLogic businessLogic;

    static Persistence persistence;

    ClientManager manager;

    @BeforeAll
    static public void setup() {
      businessLogic = BusinessLogicFactory.getImplementation(persistence);

    }

    @Test
    public void testGetAllClient() {

    }
}
