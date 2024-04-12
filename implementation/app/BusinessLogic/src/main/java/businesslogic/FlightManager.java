package businesslogic;

import datarecords.Airport;
import datarecords.Flight;
//import persistence.FlightService;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.stream.Collectors;

// For the moment this is only for direct fllight!!!!
public class FlightManager {
    private final ArrayList<Flight> allFlights = new ArrayList();
    private final ArrayList<Flight> result = new ArrayList<>();


    public FlightManager() {//param: FlightService flightService
        //this.flightService = flightService;
     this.refresh();
    }

    public void refresh() {
        allFlights.clear();

        //allFlights.addAll(flightService.getAll());
    }
    //ONLY RETURNS DIRECT!!!
    private ArrayList<Flight> getSpecific(Airport departure, Airport arrival, LocalDate startDate) {
        result.clear();
        result.addAll(allFlights.stream()
                .filter(e -> e.start.equals(startDate) &&
                        e.route.source.equals(departure) &&
                        e.route.destination.equals(arrival))
                .toList());
        return result;
    }

//    public void filterCheap() {
//        result.sort(Comparator.comparingInt(f -> f.length));
//    }

    public void filterFast() {
        result.sort((f1, f2) -> {
            long diff1 = ChronoUnit.DAYS.between(f1.start, f1.end);
            long diff2 = ChronoUnit.DAYS.between(f2.start, f2.end);
            return Long.compare(diff1, diff2);
        });
    }
    

}
