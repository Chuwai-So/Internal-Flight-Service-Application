package datarecords;

public class Airline {
    public final String iata;
    public final String name;
    public final String icao;
    public final String callsign;
    public final String country;

    public Airline(String iata, String name, String icao, String callsign, String country) {
        this.iata = iata;
        this.name = name;
        this.icao = icao;
        this.callsign = callsign;
        this.country = country;
    }
}
