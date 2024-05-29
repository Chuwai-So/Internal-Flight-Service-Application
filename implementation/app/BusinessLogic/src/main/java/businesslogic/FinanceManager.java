package businesslogic;

import datarecords.DiscountTimed;
import datarecords.DiscountTimedTimeframe;
import persistence.FinanceManagerService;

import java.util.List;

public class FinanceManager {

    BusinessLogic businessLogic;

    //yet to implement

    public FinanceManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
    }

    public void insertTimedDiscounts(String earlyBirdPercentage, String earlyBirdTime, String lastMinutePercentage, String lastMinuteTime, int userId) {
        try {
            double earlyBirdPerD = Double.valueOf(earlyBirdPercentage);
            double earlyBirdTimeD = Double.valueOf(earlyBirdTime);
            double lastMinutePerD = Double.valueOf(lastMinutePercentage);
            double lastMinuteTimeD = Double.valueOf(lastMinuteTime);
            if (earlyBirdPerD > 100 || earlyBirdTimeD > 100 || lastMinutePerD > 100 || lastMinuteTimeD > 100) {
                System.out.println("You cannot give a percentage over 100");
                return;
            }
            if (earlyBirdPerD < 0 || earlyBirdTimeD < 0 || lastMinutePerD < 0 || lastMinuteTimeD < 0) {
                System.out.println("You cannot give negative percentages");
                return;
            }
            DiscountTimed earlyBird = new DiscountTimed(earlyBirdPerD, earlyBirdTimeD, DiscountTimedTimeframe.BEFORE, userId);
            DiscountTimed lastMinute = new DiscountTimed(lastMinutePerD, lastMinuteTimeD, DiscountTimedTimeframe.AFTER, userId);

            // call the persistence Method
            FinanceManagerService financeManagerService = businessLogic.getPersistence().getFinanceManagerService();
            financeManagerService.insertTimedDiscount(earlyBird);
            financeManagerService.insertTimedDiscount(lastMinute);

        } catch (NumberFormatException e) {
            System.out.println("Pls insert a number");
        }

    }

    public List<DiscountTimed> getCurrentDiscounts() {
        return businessLogic.getPersistence().getFinanceManagerService().getCurrentDiscounts();
    }
    //yet to implement
    // public List<DiscountGlobal> getAllGlobalDiscounts(){}

    // public void insertGlobalDiscount(DiscountGlobal discountGlobal){}

    // public List<Double> getLatestPPK(){
    //     return businessLogic.getPersistence().getFlightPriceService().getLatestPPK();
    // }
//
    // public void insertPPK (Double price, Double percentage, Integer employee){
    //     businessLogic.getPersistence().getFlightPriceService().insertPPK(price,percentage,employee);
    // }
}
