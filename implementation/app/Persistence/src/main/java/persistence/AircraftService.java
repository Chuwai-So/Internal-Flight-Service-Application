package persistence;

import datarecords.Aircraft;

import java.util.List;

public interface AircraftService {
    public List<Aircraft> getAircrafts();

    public Aircraft getByIata(String iata);
}
