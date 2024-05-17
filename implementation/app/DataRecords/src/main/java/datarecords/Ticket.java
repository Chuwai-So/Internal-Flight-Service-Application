package datarecords;

import java.util.List;

public class Ticket {

    public Integer id;
    public final Client passenger;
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

    public void addBooking(Booking booking) {
        this.booking = booking;
    }

    public List<Extra> getExtras() {
        return extras;
    }


}
