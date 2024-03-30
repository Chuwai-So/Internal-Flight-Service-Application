package datarecords;

import java.time.LocalDate;

public class DiscountGlobal extends Discount {
    public Integer id;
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

    public DiscountGlobal(Integer id, double percentage, String name, LocalDate from, LocalDate until, Employee employee) {
        super(percentage);
        this.id = id;
        this.name = name;
        this.from = from;
        this.until = until;
        this.employee = employee;
    }
}
