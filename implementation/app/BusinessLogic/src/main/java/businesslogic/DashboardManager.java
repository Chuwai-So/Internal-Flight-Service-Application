package businesslogic;

import datarecords.Booking;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class DashboardManager {

    private final BusinessLogic businessLogic;
    private Integer totalSalesValue; // price of all bookings combined

    private Integer totalTicketsSold; // count of total sold Tickets

    public DashboardManager(BusinessLogic businessLogic){
        this.businessLogic = businessLogic;
    }

//    public List<Booking> getBookingsInTimeframe(ZonedDateTime startBoundary, ZonedDateTime endBoundary){
//        List<Booking> bookings = businessLogic.getPersistence().getBookingService().getAll();
//        Iterator<Booking> iterator = bookings.iterator();
//
//        while (iterator.hasNext()) {
//            Booking booking = iterator.next();
//            ZonedDateTime bookingTime = booking.getCreated(); // Annahme: Die Methode getCreated() gibt die Zeit der Buchung zurück
//
//            // Wenn die Buchung nicht innerhalb des Zeitrahmens liegt, entferne sie aus der Liste
//            if (bookingTime.isBefore(startBoundary) || bookingTime.isAfter(endBoundary)) {
//                iterator.remove();
//                // Optional: Hier könntest du die Buchung aus der Datenbank löschen
//                // businessLogic.getPersistence().getBookingService().deleteBooking(booking);
//            }
//        }
//
//        return bookings;
//
//    }
    // filtering is done in sql query
public List<Booking> getBookingsInTimeframe(ZonedDateTime startBoundary, ZonedDateTime endBoundary) {
    // List<Booking> bookings = businessLogic.getPersistence().getBookingService().getBookingsForDashboardInformationInTimeframe(startBoundary, endBoundary);
    List<Booking> allBookingsList = businessLogic.getPersistence().getBookingService().getAll();
    List<Booking> allBookingsInTimeframe = new ArrayList<>();

    for (Booking booking : allBookingsList){
        ZonedDateTime date = booking.getCreated();
        if (date.isEqual(startBoundary) || date.isEqual(endBoundary) || date.isAfter(startBoundary) && date.isBefore(endBoundary)){
            allBookingsInTimeframe.add(booking);
        }
    }
    for (Booking booking : allBookingsInTimeframe) {
        System.out.println(booking.toString());
    }
    return allBookingsInTimeframe;
}

    public Integer getBookingsCountInTimeframe(ZonedDateTime startBoundary, ZonedDateTime endBoundary){
        // return all bookings in the given timeframe to get ticket count, date and upgrades(price)
        Integer integer = businessLogic.getPersistence().getBookingService().getCountInTimeframe(startBoundary, endBoundary);
        return integer;
    }

    public Double getAllBookingsSalesValue(){
        List<Booking> allBookings = businessLogic.getPersistence().getBookingService().getAll();
        Double price = 0.0;

        for(Booking booking : allBookings){
           double bookingPrice = booking.getPrice();
           price = price + bookingPrice;
        }
        return price;
    }

    public Integer getAllBookingsCountSalesValue(){
        List<Booking> allBookings = businessLogic.getPersistence().getBookingService().getAll();
        Integer count = allBookings.size();
        return count;
    }



    public Integer dpgBookingCountPerDay(List<Booking> bookings, ZonedDateTime date){
        Integer i = 0;

        String day = formatZonedDateTime(date);
        for (Booking booking : bookings){
            String bookingDay = formatZonedDateTime(booking.getCreated());
            if (bookingDay.equalsIgnoreCase(day)){
                i++;
            }
        }
        //Count bookings in List per day and return count (to generate data points in line graph)
        System.out.println("Count per Day: " + i);
        return i;
    }

    public Double dpgSalesValuePerDay(List<Booking> bookings, ZonedDateTime date){
        double salesValueOfDay = 0.0;
        String day = formatZonedDateTime(date);

        for (Booking booking : bookings){
            String bookingDay = formatZonedDateTime(booking.getCreated());
            if (bookingDay.equalsIgnoreCase(day)){
                salesValueOfDay += booking.getPrice();
            }
        }
        //Count bookings in List per day and return total sales value for day (to generate data points in line graph)
        System.out.println("SalesValue of Day: " + salesValueOfDay);
        return salesValueOfDay / 1000;
    }

    public Integer getDaysCountInBetweenBoundaries(ZonedDateTime startBoundary, ZonedDateTime endBoundary) {

        long daysBetween = ChronoUnit.DAYS.between(startBoundary.toLocalDate(), endBoundary.toLocalDate());

        return Math.toIntExact(daysBetween) + 1;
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

        // Füge die Endgrenze zur Liste hinzu
        daysList.add(endBoundary);

        return daysList;
    }

//    public Integer getExtraCount(List<Booking> bookings, String extraToSearchFor){
//        // gets bookings and retrieves extras per booking to calculate percentage of each extra compared to total amount
//        return null;
//    }

    public static String formatZonedDateTime(ZonedDateTime zonedDateTime) {
        // Create a DateTimeFormatter for the desired format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Format the ZonedDateTime object using the formatter
        String formattedDate = zonedDateTime.format(formatter);

        return formattedDate;
    }


}
