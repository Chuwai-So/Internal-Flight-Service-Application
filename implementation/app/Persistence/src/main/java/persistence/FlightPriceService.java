package persistence;

import datarecords.Employee;

import java.util.List;

public interface FlightPriceService {

    public void insertPPK(Double price, Double percentage, Integer employeeID);

    public List<Double> getLatestPPK();
}
