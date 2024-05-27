package persistence;

import datarecords.Airline;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class AirlineServiceImplTest {
    static Persistence persistence;

    @BeforeAll
    static void setUp() {
        persistence = PersistenceFactory.getImplementation();
    }

    @Test
    void getAll() {
        List<Airline> airlines = persistence.getAirlineService().getAirlines();
        assertThat(airlines.size()).isEqualTo(452);
        assertThat(airlines.getFirst().iata).isEqualTo("2B");
        assertThat(airlines.getFirst().icao).isEqualTo("ARD");
        assertThat(airlines.getFirst().name).isEqualTo("Aerocondor");
        assertThat(airlines.getFirst().callsign).isEqualTo("AEROCONDOR");
        assertThat(airlines.getFirst().country).isEqualTo("Portugal");
    }
}
