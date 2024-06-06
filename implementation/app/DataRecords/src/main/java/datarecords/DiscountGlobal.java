package datarecords;

import java.time.LocalDate;
import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DiscountGlobal that = (DiscountGlobal) o;
        return employeeId == that.employeeId && Double.compare(percentage, that.percentage) == 0 && Objects.equals(id, that.id) && Objects.equals(from, that.from) && Objects.equals(until, that.until);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, from, until, employeeId, percentage);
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
