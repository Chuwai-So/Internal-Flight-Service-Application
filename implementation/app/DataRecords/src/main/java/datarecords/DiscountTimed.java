package datarecords;

import java.time.LocalDate;

public class DiscountTimed extends Discount {
    public Integer id;
    public final String name;
    public final double delta;
    public final DiscountTimedTimeframe timeframe;
    public final Employee employee;

    public DiscountTimed(double percentage, String name, double delta, DiscountTimedTimeframe timeframe, Employee employee) {
        super(percentage);
        this.name = name;
        this.delta = delta;
        this.timeframe = timeframe;
        this.employee = employee;
    }

    public DiscountTimed(Integer id, double percentage, String name, double delta, DiscountTimedTimeframe timeframe, Employee employee) {
        super(percentage);
        this.id = id;
        this.name = name;
        this.delta = delta;
        this.timeframe = timeframe;
        this.employee = employee;
    }
}
