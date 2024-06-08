package businesslogic;

import datarecords.Booking;
import datarecords.Extra;
import datarecords.ExtraType;
import datarecords.Ticket;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class DashboardManager {

    private final BusinessLogic businessLogic;

    public DashboardManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
    }


    public List<Booking> getBookingsInTimeframe(ZonedDateTime startBoundary, ZonedDateTime endBoundary) throws IllegalArgumentException {

        if (startBoundary == null || endBoundary == null) {
            throw new IllegalArgumentException("StartBoundary and EndBoundary cannot be null");
        }

        List<Booking> allBookingsList = businessLogic.getPersistence().getBookingService().getAllInTimeframe(startBoundary, endBoundary);
        List<Booking> allBookingsInTimeframe = new ArrayList<>();

        for (Booking booking : allBookingsList) {
            ZonedDateTime date = booking.getCreated();
            if (date.isEqual(startBoundary) || date.isEqual(endBoundary) || date.isAfter(startBoundary) && date.isBefore(endBoundary)) {
                allBookingsInTimeframe.add(booking);
            }
        }
        for (Booking booking : allBookingsInTimeframe) {
            System.out.println(booking.toString());
        }
        return allBookingsInTimeframe;
    }


    public Double getAllBookingsSalesVolume() {
        List<Booking> allBookings = businessLogic.getPersistence().getBookingService().getAll();
        double price = 0.0;

        for (Booking booking : allBookings) {
            double bookingPrice = booking.getPrice();
            price = price + bookingPrice;
        }
        return roundTo2Digits(price);
    }

    public Integer getAllBookingsCount() {
        List<Booking> allBookings = businessLogic.getPersistence().getBookingService().getAll();
        return allBookings.size();
    }


    public Integer dpgBookingCountPerDay(List<Booking> bookings, ZonedDateTime date) {
        Integer i = 0;

        String day = formatZonedDateTime(date);
        for (Booking booking : bookings) {
            String bookingDay = formatZonedDateTime(booking.getCreated());
            if (bookingDay.equalsIgnoreCase(day)) {
                i++;
            }
        }
        //Count bookings in List per day and return count (to generate data points in line graph)
        System.out.println("Count per Day: " + i);
        return i;
    }

    public Double dpgSalesVolumePerDay(List<Booking> bookings, ZonedDateTime date, double divider) {
        double salesValueOfDay = 0.0;
        String day = formatZonedDateTime(date);

        for (Booking booking : bookings) {
            String bookingDay = formatZonedDateTime(booking.getCreated());
            if (bookingDay.equalsIgnoreCase(day)) {
                salesValueOfDay += booking.getPrice();
            }
        }
        //Count bookings in List per day and return total sales value for day (to generate data points in line graph)
        System.out.println("SalesValue of Day: " + salesValueOfDay);
        if (divider != 0) {
            salesValueOfDay /= divider;
        }
        return salesValueOfDay  ;
    }


    public List<ZonedDateTime> getDaysInBetweenBoundaries(ZonedDateTime startBoundary, ZonedDateTime endBoundary) {
        List<ZonedDateTime> daysList = new ArrayList<>();

        // Füge die Startgrenze zur Liste hinzu
        daysList.add(startBoundary);

        // Iteriere über jeden Tag in der Spanne und füge ihn der Liste hinzu
        ZonedDateTime currentDate = startBoundary.plusDays(1);
        while (currentDate.isBefore(endBoundary) || currentDate.isEqual(endBoundary)) {
            daysList.add(currentDate);
            currentDate = currentDate.plusDays(1);
        }

        return daysList;
    }


    public String formatZonedDateTime(ZonedDateTime zonedDateTime) {
        // Create a DateTimeFormatter for the desired format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        // Format the ZonedDateTime object using the formatter
        return zonedDateTime.format(formatter);
    }


    public Integer getExtraCount(List<Booking> bookings, ExtraType extraToSearchFor) {
        Integer count = 0;
        for (Booking booking : bookings) {
            List<Ticket> ticketList = booking.getTickets();
            for (Ticket ticket : ticketList) {
                List<Extra> extraList = ticket.getExtras();
                for (Extra extra : extraList) {
                    if (extra.getType().equals(extraToSearchFor)) {
                        count++;
                    }
                }
            }
        }
        // gets bookings and retrieves extras per booking to calculate percentage of each extra compared to total amount
        return count;
    }

    public List<ZonedDateTime> dateConverter(LocalDate start, LocalDate end) {
        // Datumswerte aus den DatePickers abrufen

        // Zeitzone des Systems abrufen
        ZoneId zoneId = ZoneId.systemDefault();
        // Start- und End-Datum in ZonedDateTime-Objekte umwandeln
        ZonedDateTime zonedStart = start.atStartOfDay(zoneId);
        ZonedDateTime zonedEnd = end.atStartOfDay(zoneId);

        if (zonedStart.isEqual(zonedEnd)) {
            zonedEnd = zonedEnd.plusHours(24);
        }

        if (end.isBefore(start)) {
            ZonedDateTime placeholder = null;
            placeholder = zonedEnd;
            zonedEnd = zonedStart;
            zonedStart = placeholder;
        }
        ArrayList<ZonedDateTime> result = new ArrayList<>();
        result.add(0, zonedStart);
        result.add(1, zonedEnd);
        return result;
    }

    public double roundTo2Digits(double toRound) {

        BigDecimal bd = new BigDecimal(Double.toString(toRound));
        bd = bd.setScale(2, RoundingMode.HALF_UP);

        return bd.doubleValue();
    }


}
