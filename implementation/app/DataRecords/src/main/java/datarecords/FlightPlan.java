package datarecords;

import java.lang.reflect.Array;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.ArrayList;

public class FlightPlan {

    private int id;
    ArrayList<Flight> list = new ArrayList<>();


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
        return result;
    }

    public String getDuration() {
       Duration duration = Duration.between(list.getLast().end, list.getFirst().start);
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        return hours + " hour " + minutes + " Minutes";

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


    }

