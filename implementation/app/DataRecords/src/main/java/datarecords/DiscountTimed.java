package datarecords;

import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DiscountTimed that = (DiscountTimed) o;
        return Double.compare(delta, that.delta) == 0 && employeeId == that.employeeId && Objects.equals(id, that.id) && timeframe == that.timeframe;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, delta, timeframe, employeeId);
    }
}
