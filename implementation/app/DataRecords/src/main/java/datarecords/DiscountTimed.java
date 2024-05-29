package datarecords;

import java.time.LocalDate;

public class DiscountTimed extends Discount {
    public Integer id;
    public final double delta;
    public final DiscountTimedTimeframe timeframe;
    public final Employee employee;

    public DiscountTimed(double percentage, double delta, DiscountTimedTimeframe timeframe, Employee employee) {
        super(percentage);
        this.delta = delta;
        this.timeframe = timeframe;
        this.employee = employee;
    }

    public DiscountTimed(Integer id, double percentage, double delta, DiscountTimedTimeframe timeframe, Employee employee) {
        super(percentage);
        this.id = id;
        this.delta = delta;
        this.timeframe = timeframe;
        this.employee = employee;
    }
}
