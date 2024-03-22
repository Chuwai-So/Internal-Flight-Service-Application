package datarecords;

import java.time.LocalDate;

public class DiscountTimed extends Discount {
    public final String name;
    public final double delta;
    public final boolean later;
    public final Employee employee;

    public DiscountTimed(double percentage, String name, double delta, boolean later, Employee employee) {
        super(percentage);
        this.name = name;
        this.delta = delta;
        this.later = later;
        this.employee = employee;
    }
}
