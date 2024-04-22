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

    public double getDistance() {
        final int R = 6371;
        double latDistance = Math.toRadians(this.destination.latitude - this.source.latitude);
        double lonDistance = Math.toRadians(this.destination.longitude - this.source.longitude);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(source.latitude)) * Math.cos(Math.toRadians(destination.latitude))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        double distance = R * c; // Distance in kilometers
        return distance;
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
