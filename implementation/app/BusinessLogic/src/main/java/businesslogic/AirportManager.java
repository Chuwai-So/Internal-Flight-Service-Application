package businesslogic;

import datarecords.Airport;
import persistence.AirportService;

import java.util.ArrayList;
import java.util.List;

public class AirportManager {

    List<Airport> airports = new ArrayList<>();
    AirportService airportService;

    public AirportManager(BusinessLogic businessLogic, AirportService airportService) {

        this.airportService = airportService;
        refresh();

    }

    public void refresh() {

        airports.clear();
        airports = airportService.getAirports();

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
