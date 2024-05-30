package businesslogic;

import datarecords.DiscountTimed;
import datarecords.Employee;

import java.util.List;

public class FinanceManager {

    BusinessLogic businessLogic;

    //yet to implement

    public FinanceManager(BusinessLogic businessLogic){
        this.businessLogic = businessLogic;
    }

    public void insertTimedDiscounts(DiscountTimed earlyBird, DiscountTimed lastMinute) {

    }
    //yet to implement
    // public DiscountTimed getEarlyBird(){}

    // public DiscountTimed getLastMinute(){}

    // public List<DiscountGlobal> getAllGlobalDiscounts(){}
    
    // public void insertGlobalDiscount(DiscountGlobal discountGlobal){}

    public List<Double> getLatestPPK(){
        return businessLogic.getPersistence().getFlightPriceService().getLatestPPK();
    }

    public void insertPPK (Double price, Double percentage, Integer employee){
        businessLogic.getPersistence().getFlightPriceService().insertPPK(price,percentage,employee);
    }

    public boolean checkInputFormat(String input){
        String regex = "^\\d{2}\\.\\d{2}$";
        return input.matches(regex);
    }
}
