package businesslogic;

import datarecords.Airport;
import datarecords.Flight;
import datarecords.FlightPlan;
import datarecords.RouteTrips;
import persistence.FlightService;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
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


    public ArrayList<FlightPlan> getBestFlightPlans(Airport from, Airport to, int maxStops, LocalDate date, int maxOverlayHours) {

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

                } else {

                    RouteTrips newTrip = new RouteTrips(routeTrip);
                    newTrip.removeFirst();

                    ZonedDateTime beginn = flight.end.plusHours(1);
                    ZonedDateTime end = flight.end.plusHours(maxOverlayHours);

                    getBestFlightPlansRecursive(flightPlan, finalResult, newTrip, beginn, end, maxOverlayHours);

                }
            }
        }
        //for now

        int i = 0;
        for (FlightPlan flightPlan : finalResult) {

            flightPlan.setId(i);
            i++;
        }

        if (finalResult.isEmpty()) {
            System.out.println("No result");
        }
        return finalResult;

    }

    public void getBestFlightPlansRecursive(FlightPlan flightPlan, ArrayList<FlightPlan> finalResult, RouteTrips consideredTrip, ZonedDateTime beginn, ZonedDateTime end, int maxOverlayHours) {

        List<Flight> flightsPossible = flightService.getSpecificFlight(consideredTrip.getFirstRoute(), beginn, end);

        for (Flight flight : flightsPossible) {

            flightPlan.add(flight);

            if (consideredTrip.getSize() == 1) {

                finalResult.add(flightPlan);

            } else {

                RouteTrips newTrip = new RouteTrips(consideredTrip);
                newTrip.removeFirst();

                ZonedDateTime newBeginn = flight.end.plusHours(1);
                ZonedDateTime newEnd = flight.end.plusHours(maxOverlayHours);

                getBestFlightPlansRecursive(flightPlan, finalResult, newTrip, newBeginn, newEnd, maxOverlayHours);

            }
        }
    }

    public List<Flight> getFlights(RouteTrips trip, ZonedDateTime earlyStart, ZonedDateTime lateStart, long layover) {
        int stops = trip.getSize();

        for (int i = 0; i < stops; i++) {
            List<Flight> result = flightService.getSpecificFlight(trip.get(i), earlyStart.plusHours(1), lateStart.plusHours(layover));
        }
        return null;
    }


}

