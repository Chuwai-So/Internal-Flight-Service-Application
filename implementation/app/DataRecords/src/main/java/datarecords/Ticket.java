package datarecords;

import java.util.ArrayList;
import java.util.List;

public class Ticket {

    public Integer id;
    public final Client passenger;
    public Integer passengerID;

    public final Flight flight;
    public final String seat;
    public final boolean upgraded;

    public final List<Extra> extras;

    public Booking booking;

    public Ticket(Client passenger, Flight flight, String seat, boolean upgraded, List<Extra> extras, Booking booking) {
        this.passenger = passenger;
        this.flight = flight;
        this.seat = seat;
        this.upgraded = upgraded;
        this.extras = extras;
        this.booking = booking;
    }

    public Ticket(Integer id, Client passenger, Flight flight, String seat, boolean upgraded, List<Extra> extras, Booking booking) {
        this.id = id;
        this.passenger = passenger;
        this.flight = flight;
        this.seat = seat;
        this.upgraded = upgraded;
        this.extras = extras;
        this.booking = booking;
    }

    public Ticket(Integer id, Client passenger, Flight flight, String seat, boolean upgraded, List<Extra> extras) {
        this.id = id;
        this.passenger = passenger;
        this.flight = flight;
        this.seat = seat;
        this.upgraded = upgraded;
        this.extras = extras;
    }

    public Ticket(Client passenger, boolean upgraded, List<Extra> extras) {
        this.passenger = passenger;
        this.passengerID = passenger.id;
        this.upgraded = upgraded;
        this.extras = extras;
        this.flight = null;
        this.seat = null;
    }

    public void addBooking(Booking booking) {
        this.booking = booking;
    }

    public List<Extra> getExtras() {
        return extras;
    }

    public Integer getPassengerID() {
        return passengerID;
    }

    public List<ExtraType> getExtrasAsString() {
        List<ExtraType> extraTypes = new ArrayList<>();
        for (Extra extra : extras) {
            extraTypes.add(extra.getType());
        }
        return extraTypes;
    }

    public String getPassengerFullName() {
        return this.passenger.firstname + " " + this.passenger.lastname;
    }
}
