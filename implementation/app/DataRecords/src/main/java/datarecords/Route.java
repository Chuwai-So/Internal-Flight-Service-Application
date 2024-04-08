package datarecords;

import java.util.List;

public class Route {
    public final Integer id;
    public final Airport source;
    public final Airport destination;
    public final Airline airline;
    public final boolean codeshare;
    public final List<String> equipments;

    public Route(Integer id, Airport source, Airport destination, Airline airline, boolean codeshare, List<String> equipments) {
        this.id = id;
        this.source = source;
        this.destination = destination;
        this.airline = airline;
        this.codeshare = codeshare;
        this.equipments = equipments;
    }

    public Route(Integer id, Airport source, Airport destination, boolean codeshare, List<String> equipments) {
        this.id = id;
        this.source = source;
        this.destination = destination;
        this.codeshare = codeshare;
        this.equipments = equipments;
        this.airline = null;
    }

}
