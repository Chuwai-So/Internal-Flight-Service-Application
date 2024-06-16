package datarecords;

import java.time.Duration;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class FlightPlan {

    private int id;
    public ArrayList<Flight> list = new ArrayList<>();

    ArrayList<Flight> flightsNames = new ArrayList<>();

    public Double distance;
    public String duration;

    public Double price;


    public FlightPlan(Flight flight) {
        this.list.add(flight);
    }

    public FlightPlan(FlightPlan plan) {
        list.addAll(plan.list);
    }

    public void add(Flight flight) {
        list.add(flight);
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public double getDistance() {
        double result = 0;
        for (Flight flight : list) {
            result += flight.route.getDistance();
        }
        this.distance = result;
        return this.distance;
    }

    public String getDuration() {
        Duration duration = Duration.between(list.getLast().end, list.getFirst().start);
        long hours = Math.abs(duration.toHours());
        long minutes = Math.abs(duration.toMinutes() % 60);

        this.duration = hours + "H " + minutes + " Min";
        return this.duration;

    }

    public int getSize() {
        return list.size();
    }

    @Override
    public String toString() {
        return "FlightPlan{" +
                "list=" + list +
                '}';
    }

    public String getFlights() {
        StringBuilder flights = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            Flight flight = list.get(i);
            flights.append(flight.route.source.city);
            if (i < list.size() - 1) {
                flights.append(" -> ");
            } else {
                flights.append(" -> ").append(flight.route.destination.city);
            }
        }
        return flights.toString();
    }

    public ArrayList<Flight> getFlightsAsList() {
        return list;
    }

}

