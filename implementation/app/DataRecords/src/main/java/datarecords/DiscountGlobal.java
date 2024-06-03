package datarecords;

import java.time.LocalDate;

public class DiscountGlobal extends Discount {
    public Integer id;
    public final LocalDate from;
    public final LocalDate until;
    public final int employeeId;
    public final double percentage;

    public Integer getId() {
        return id;
    }

    public LocalDate getFrom() {
        return from;
    }

    public LocalDate getUntil() {
        return until;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public double getPercentage() {
        return percentage;
    }

    public DiscountGlobal(double percentage, LocalDate from, LocalDate until, int employee) {
        super(percentage);
        this.percentage = percentage;
        this.from = from;
        this.until = until;
        this.employeeId = employee;
    }

    public DiscountGlobal(Integer id, double percentage, LocalDate from, LocalDate until, int employee) {
        super(percentage);
        this.percentage = percentage;
        this.id = id;
        this.from = from;
        this.until = until;
        this.employeeId = employee;
    }
}
