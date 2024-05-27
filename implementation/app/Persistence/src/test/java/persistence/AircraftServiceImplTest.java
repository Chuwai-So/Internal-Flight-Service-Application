package persistence;

import datarecords.Aircraft;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class AircraftServiceImplTest {
    static Persistence persistence;

    @BeforeAll
    static void setUp() {
        persistence = PersistenceFactory.getImplementation();
    }

    @Test
    void getAircrafts() {
        List<Aircraft> aircrafts = persistence.getAircraftService().getAircrafts();
        assertThat(aircrafts.size()).isEqualTo(117);
        assertThat(aircrafts.getFirst().iata).isEqualTo("100");
        assertThat(aircrafts.getFirst().icao).isEqualTo("F100");
        assertThat(aircrafts.getFirst().model).isEqualTo("Fokker 100");
    }
}