package datarecords;

import java.util.Objects;

public class Airport {
    public final String iata;
    public final String name;
    public final String country;
    public final String city;
    public final double latitude;
    public final double longitude;

    public Airport(String iata, String name, String country, String city, double latitude, double longitude) {
        this.iata = iata;
        this.name = name;
        this.country = country;
        this.city = city;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    //for testing purposes
    public Airport(String name) {

        this.name = name;
        this.iata = null;
        this.country = null;
        this.city = null;
        this.latitude = 0.0;
        this.longitude = 0.0;
    }

    //for distance testing purposes
    public Airport(String name, double lat, double lon) {
        this.name = name;
        this.iata = null;
        this.country = null;
        this.city = null;
        this.latitude = lat;
        this.longitude = lon;
    }

    @Override
    public String toString() {
        return "Airport{" +
                "iata='" + iata + '\'' +
                ", name='" + name + '\'' +
                ", country='" + country + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Airport airport = (Airport) o;
        return Objects.equals(name, airport.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(iata, name, country, latitude, longitude);
    }
}
