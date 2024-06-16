package businesslogic;

import datarecords.Airport;

import java.util.ArrayList;
import java.util.List;

public class AirportManager {
    private final BusinessLogic businessLogic;

    List<Airport> airports = new ArrayList<>();

    public AirportManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
        refresh();
    }

    public void refresh() {
        airports.clear();
        airports = businessLogic.getPersistence().getAirportService().getAirports();
    }

    public List<String> getAllAirportNames() {
        ArrayList<String> airportNames = new ArrayList<>();

        for (Airport airport : airports) {

            airportNames.add(airport.name);
        }
        return airportNames;
    }

    public List<Airport> getAllAirports() {
        return airports;
    }
}
