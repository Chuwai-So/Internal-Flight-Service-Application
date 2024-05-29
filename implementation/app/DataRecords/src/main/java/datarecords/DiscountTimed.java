package datarecords;

public class DiscountTimed extends Discount {
    public Integer id;
    public final double delta;
    public final DiscountTimedTimeframe timeframe;
    public final int employeeId;

    public DiscountTimed(double percentage, double delta, DiscountTimedTimeframe timeframe, int employee) {
        super(percentage);
        this.delta = delta;
        this.timeframe = timeframe;
        this.employeeId = employee;
    }

    public DiscountTimed(Integer id, double percentage, double delta, DiscountTimedTimeframe timeframe, int employee) {
        super(percentage);
        this.id = id;
        this.delta = delta;
        this.timeframe = timeframe;
        this.employeeId = employee;
    }
}
