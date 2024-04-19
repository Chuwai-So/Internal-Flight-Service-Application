package datarecords;

public class Route {
    public final Integer id;
    public final Airport source;
    public final Airport destination;
    public final Airline airline;
    public final boolean codeshare;

    public Route(Integer id, Airport source, Airport destination, Airline airline, boolean codeshare) {
        this.id = id;
        this.source = source;
        this.destination = destination;
        this.airline = airline;
        this.codeshare = codeshare;
    }

    public Route(Integer id, Airport source, Airport destination, boolean codeshare) {
        this.id = id;
        this.source = source;
        this.destination = destination;
        this.codeshare = codeshare;
        this.airline = null;
    }

    public Route(Integer id, Airport source, Airport destination) {

        this.id = id;
        this.source = source;
        this.destination = destination;
        this.codeshare = false;
        this.airline = null;
    }

    public Route(Airport source, Airport destination) {
        this.id = null;
        this.source = source;
        this.destination = destination;
        this.codeshare = false;
        this.airline = null;
    }



    @Override
    public String toString() {
        return "Route{" +
                "id=" + id +
                ", source=" + source +
                ", destination=" + destination +
                '}';
    }
}
