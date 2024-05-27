package persistence;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RouteServiceImplTest {
    static Persistence persistence;

    @BeforeAll
    static void setUp() {
        persistence = PersistenceFactory.getImplementation();
    }

    @Test
    void getRoutes() {
        assertThat(persistence.getRouteService().getRoutes().size()).isEqualTo(53987);
    }

    @Test
    void getRoutesRaw() {
        assertThat(persistence.getRouteService().getRoutesRaw().size()).isEqualTo(32046);
    }
}
