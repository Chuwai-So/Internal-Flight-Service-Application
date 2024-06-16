package businesslogic;

import datarecords.Airport;
import datarecords.Flight;
import datarecords.FlightPlan;
import datarecords.RoutePlan;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// For the moment this is only for direct fllight!!!!
public class FlightManager {
    private final BusinessLogic businessLogic;

    public FlightManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
    }

    public ArrayList<FlightPlan> getBestFlightPlans(Airport from, Airport to, int maxStops, LocalDate date, int minOverlayHours, int maxOverlayHours) throws FlightNotFoundException {
        ZonedDateTime beginOfDate = date.atStartOfDay(ZoneId.systemDefault());
        ZonedDateTime endOfDate = beginOfDate.plusDays(1);
        ArrayList<RoutePlan> fiveBestRouteTrips = businessLogic.getRouteManager().getFiveBest(from, to, maxStops);
        ArrayList<FlightPlan> finalResult = new ArrayList<>();

        for (RoutePlan routeTrip : fiveBestRouteTrips) {
            List<Flight> flightsPossible = businessLogic.getPersistence().getFlightService().getSpecificFlight(routeTrip.getFirstRoute(), beginOfDate, endOfDate);

            if (flightsPossible.isEmpty()) {
                System.out.println("Persistence failed");
            }

            for (Flight flight : flightsPossible) {
                FlightPlan flightPlan = new FlightPlan(flight);

                if (routeTrip.getSize() == 1) {
                    finalResult.add(flightPlan);
                    continue;
                }

                RoutePlan newTrip = new RoutePlan(routeTrip);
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
            throw new FlightNotFoundException("Couldn't find any Trips");
        }

        return finalResult;

    }

    public void getBestFlightPlansRecursive(FlightPlan flightPlan, ArrayList<FlightPlan> finalResult, RoutePlan consideredTrip, ZonedDateTime beginn, ZonedDateTime end, int minOverlayHour, int maxOverlayHours) {
        List<Flight> flightsPossible = businessLogic.getPersistence().getFlightService().getSpecificFlight(consideredTrip.getFirstRoute(), beginn, end);

        for (Flight flight : flightsPossible) {
            FlightPlan newPlan = new FlightPlan(flightPlan);
            newPlan.add(flight);

            if (consideredTrip.getSize() == 1) {
                finalResult.add(newPlan);
                continue;
            }

            RoutePlan newTrip = new RoutePlan(consideredTrip);
            newTrip.removeFirst();
            ZonedDateTime newBeginn = flight.end.plusHours(minOverlayHour);
            ZonedDateTime newEnd = flight.end.plusHours(maxOverlayHours);
            getBestFlightPlansRecursive(newPlan, finalResult, newTrip, newBeginn, newEnd, minOverlayHour, maxOverlayHours);
        }
    }

    public List<FlightPlan> searchFlightPlans(String departure, String destination, int maxStops, LocalDate date) throws FlightNotFoundException {
        List<FlightPlan> flightPlans = getBestFlightPlans(new Airport(departure), new Airport(destination), maxStops, date, 1, 5);
        flightPlans.sort(Comparator.comparing(FlightPlan::getId));
        return flightPlans;
    }
}

