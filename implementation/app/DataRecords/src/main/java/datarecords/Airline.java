package datarecords;

public class Airline {
    public final String aida;
    public final String name;
    public final String icao;
    public final String callsign;
    public final String country;

    public Airline(String aida, String name, String icao, String callsign, String country) {
        this.aida = aida;
        this.name = name;
        this.icao = icao;
        this.callsign = callsign;
        this.country = country;
    }
}
