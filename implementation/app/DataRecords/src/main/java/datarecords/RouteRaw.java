package datarecords;

public class RouteRaw {
    final public Airport source;
    final public Airport destination;

    public RouteRaw(Airport source, Airport destination) {
        this.source = source;
        this.destination = destination;
    }

    @Override
    public String toString() {
        return "RouteRaw{" +
                "source=" + source +
                ", destination=" + destination +
                '}';
    }
}
