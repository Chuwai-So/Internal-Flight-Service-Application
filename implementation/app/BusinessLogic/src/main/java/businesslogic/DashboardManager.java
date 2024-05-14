package businesslogic;

import datarecords.Booking;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DashboardManager {

    private final BusinessLogic businessLogic;
    private Integer totalSalesValue; // price of all bookings combined

    private Integer totalTicketsSold; // count of total sold Tickets

    public DashboardManager(BusinessLogic businessLogic){
        this.businessLogic = businessLogic;
    }

    public List getBookingsInTimeframe(ZonedDateTime startBoundary, ZonedDateTime endBoundary){
        // return all bookings in the given timeframe to get ticket count, date and upgrades(price)
        return Collections.emptyList();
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



    public Integer dataPointGeneratorBookingCount(List bookings, String date){
        //Count bookings in List per day and return count (to generate data points in line graph)
        return null;
    }

    public Integer dataPointGeneratorSalesValue(List bookings, String date){
        //Count bookings in List per day and return total sales value for day (to generate data points in line graph)
        return null;
    }

    public int getDaysInBetweenBoundaries(LocalDate startBoundary, LocalDate endBoundary){
        // return days between selected boundaries
        return 0;
    }

    public Integer getExtraCount(List bookings, String extraToSearchFor){
        // gets bookings and retrieves extras per booking to calculate percentage of each extra compared to total amount
        return null;
    }


}
