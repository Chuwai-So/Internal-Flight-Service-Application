package businesslogic;

import datarecords.Airport;
import datarecords.Flight;
import datarecords.FlightPlan;
import datarecords.RouteTrips;
import persistence.FlightService;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

// For the moment this is only for direct fllight!!!!
public class FlightManager {
    private final ArrayList<Flight> allFlights = new ArrayList();
    private final ArrayList<Flight> result = new ArrayList<>();

    FlightService flightService;
    private final BusinessLogic businessLogic;


    public FlightManager(BusinessLogic businessLogic, FlightService flightService) {//param: FlightService flightService
        this.businessLogic = businessLogic;
        this.flightService = flightService;
        this.refresh();
    }

    public void refresh() {
        allFlights.clear();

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


    public void filterFast() {
        result.sort((f1, f2) -> {
            long diff1 = ChronoUnit.DAYS.between(f1.start, f1.end);
            long diff2 = ChronoUnit.DAYS.between(f2.start, f2.end);
            return Long.compare(diff1, diff2);
        });
    }


    public ArrayList<FlightPlan> getFiveBestFlightPlans(Airport from, Airport to, int maxStops, LocalDate date) {

        // get RouteTrips from the Route manager

        ZonedDateTime beginOfDate = date.atStartOfDay(ZoneId.systemDefault());
        ZonedDateTime endOfDate = beginOfDate.plusDays(1);


        ArrayList<RouteTrips> fiveBestRouteTrips = businessLogic.getRouteManager().getFiveBest(from, to, maxStops);
        ArrayList<FlightPlan> finalResult = new ArrayList<>();

        for(RouteTrips trip : fiveBestRouteTrips) {
//            //Direct FLight
//            if (trip.getSize() == 1) {
//                trip.stream().forEach(r -> {
//                    List<Flight> flights = flightService.getSpecificFlight(r,beginOfDate, endOfDate);
//                    for(Flight directtFlight : flights) {
//                        FlightPlan flightPlan = new FlightPlan(directtFlight);
//                        finalResult.add(flightPlan);
//                    }
//                });
//            }
//            trip.stream().forEach(r -> {
//                        List<Flight> flights = flightService.getSpecificFlight(r,beginOfDate, endOfDate);
//                        for(Flight directtFlight : flights) {
//                            FlightPlan flightPlan = new FlightPlan(directtFlight);
//                        }





        }




        //for now
        return null;

    }


}
