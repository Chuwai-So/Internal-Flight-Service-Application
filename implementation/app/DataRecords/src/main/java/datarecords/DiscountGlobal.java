package datarecords;

import java.time.LocalDate;

public class DiscountGlobal extends Discount {
    public final String name;
    public final LocalDate from;
    public final LocalDate until;
    public final Employee employee;

    public DiscountGlobal(double percentage, String name, LocalDate from, LocalDate until, Employee employee) {
        super(percentage);
        this.name = name;
        this.from = from;
        this.until = until;
        this.employee = employee;
    }
}
