package businesslogic;

import datarecords.Airport;
import datarecords.Flight;
import datarecords.FlightPlan;
import datarecords.RouteTrips;
import persistence.FlightService;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

// For the moment this is only for direct fllight!!!!
public class FlightManager {
    FlightService flightService;
    private final BusinessLogic businessLogic;


    public FlightManager(BusinessLogic businessLogic, FlightService flightService) {//param: FlightService flightService
        this.businessLogic = businessLogic;
        this.flightService = flightService;
    }

    public ArrayList<FlightPlan> getBestFlightPlans(Airport from, Airport to, int maxStops, LocalDate date, int minOverlayHours, int maxOverlayHours) {
        ZonedDateTime beginOfDate = date.atStartOfDay(ZoneId.systemDefault());
        ZonedDateTime endOfDate = beginOfDate.plusDays(1);
        ArrayList<RouteTrips> fiveBestRouteTrips = businessLogic.getRouteManager().getFiveBest(from, to, maxStops);
        ArrayList<FlightPlan> finalResult = new ArrayList<>();

        for (RouteTrips routeTrip : fiveBestRouteTrips) {
            List<Flight> flightsPossible = flightService.getSpecificFlight(routeTrip.getFirstRoute(), beginOfDate, endOfDate);

            if (flightsPossible.isEmpty()) {
                System.out.println("Persistence failed");
            }

            for (Flight flight : flightsPossible) {
                FlightPlan flightPlan = new FlightPlan(flight);

                if (routeTrip.getSize() == 1) {
                    finalResult.add(flightPlan);
                    continue;
                }

                RouteTrips newTrip = new RouteTrips(routeTrip);
                newTrip.removeFirst();

                ZonedDateTime beginn = flight.end.plusHours(minOverlayHours);
                ZonedDateTime end = flight.end.plusHours(maxOverlayHours);

                getBestFlightPlansRecursive(flightPlan, finalResult, newTrip, beginn, end, minOverlayHours, maxOverlayHours);
            }
        }

        for (int i = 0; i < finalResult.size(); i++) {
            finalResult.get(i).setId(i);
        }

        if (finalResult.isEmpty()) {
            System.out.println("No result");
        }

        return finalResult;

    }

    public void getBestFlightPlansRecursive(FlightPlan flightPlan, ArrayList<FlightPlan> finalResult, RouteTrips consideredTrip, ZonedDateTime beginn, ZonedDateTime end, int minOverlayHour, int maxOverlayHours) {
        List<Flight> flightsPossible = flightService.getSpecificFlight(consideredTrip.getFirstRoute(), beginn, end);

        for (Flight flight : flightsPossible) {
            FlightPlan newPlan = new FlightPlan(flightPlan);
            newPlan.add(flight);

            if (consideredTrip.getSize() == 1) {
                finalResult.add(newPlan);
                continue;
            }

            RouteTrips newTrip = new RouteTrips(consideredTrip);
            newTrip.removeFirst();
            ZonedDateTime newBeginn = flight.end.plusHours(minOverlayHour);
            ZonedDateTime newEnd = flight.end.plusHours(maxOverlayHours);
            getBestFlightPlansRecursive(newPlan, finalResult, newTrip, newBeginn, newEnd, minOverlayHour, maxOverlayHours);
        }
    }
}

