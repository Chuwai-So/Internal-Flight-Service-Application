package datarecords;

public class Airport {
    public final String iata;
    public final String name;
    public final String country;
    public final double latitude;
    public final double longitude;

    public Airport(String iata, String name, String country, double latitude, double longitude) {
        this.iata = iata;
        this.name = name;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
    }
}
