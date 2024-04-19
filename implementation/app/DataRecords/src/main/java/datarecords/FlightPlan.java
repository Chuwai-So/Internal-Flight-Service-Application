package datarecords;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class FlightPlan {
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
