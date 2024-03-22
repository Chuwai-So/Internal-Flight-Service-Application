package datarecords;

import java.util.List;

public class Ticket {
    public final Client passenger;
    public final Flight flight;
    public final String seat;
    public final boolean upgraded;
    public final List<Extra> extras;

    public Ticket(Client passenger, Flight flight, String seat, boolean upgraded, List<Extra> extras) {
        this.passenger = passenger;
        this.flight = flight;
        this.seat = seat;
        this.upgraded = upgraded;
        this.extras = extras;
    }
}
