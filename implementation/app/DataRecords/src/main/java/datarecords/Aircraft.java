package datarecords;

public class Aircraft {
    public final String iata;
    public final String icao;
    public final String model;

    public Aircraft(String iata, String icao, String model) {
        this.iata = iata;
        this.icao = icao;
        this.model = model;
    }
}
