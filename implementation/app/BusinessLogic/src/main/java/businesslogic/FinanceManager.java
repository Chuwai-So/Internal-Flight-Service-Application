package businesslogic;

import datarecords.DiscountGlobal;
import datarecords.DiscountTimed;
import datarecords.DiscountTimedTimeframe;
import persistence.FinanceManagerService;
import persistence.PersistenceDatabaseQueryException;

import java.time.LocalDate;
import java.util.List;

public class FinanceManager {

    BusinessLogic businessLogic;
    FinanceManagerService financeManagerService;

    //yet to implement

    public FinanceManager(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
        this.financeManagerService = businessLogic.getPersistence().getFinanceManagerService();
    }

    public void insertTimedDiscounts(String earlyBirdPercentage, String earlyBirdTime, String lastMinutePercentage, String lastMinuteTime, int userId) throws NumberToHighException, NegativeNumberException, NumberFormatException, PersistenceDatabaseQueryException {

        double earlyBirdPerD = Double.valueOf(earlyBirdPercentage);
        double earlyBirdTimeD = Double.valueOf(earlyBirdTime);
        double lastMinutePerD = Double.valueOf(lastMinutePercentage);
        double lastMinuteTimeD = Double.valueOf(lastMinuteTime);
        if (earlyBirdPerD > 100 || lastMinutePerD > 100) {
            throw new NumberToHighException("The percentage inserted should not be\nhigher than 100");
        }
        if (earlyBirdPerD < 0 || earlyBirdTimeD < 0 || lastMinutePerD < 0 || lastMinuteTimeD < 0) {
            throw new NegativeNumberException("You can not insert negative numbers");
        }
        DiscountTimed earlyBird = new DiscountTimed(earlyBirdPerD, earlyBirdTimeD, DiscountTimedTimeframe.BEFORE, userId);
        DiscountTimed lastMinute = new DiscountTimed(lastMinutePerD, lastMinuteTimeD, DiscountTimedTimeframe.AFTER, userId);

        // call the persistence Method
        financeManagerService.insertTimedDiscount(earlyBird);
        financeManagerService.insertTimedDiscount(lastMinute);

    }

    public List<DiscountTimed> getCurrentTimedDiscounts() {
        return businessLogic.getPersistence().getFinanceManagerService().getCurrentTimedDiscounts();
    }

    //yet to implement
    public List<DiscountGlobal> getCurrentGlobalDiscounts() {
        return businessLogic.getPersistence().getFinanceManagerService().getCurrentGlobalDiscounts();
    }

    public void insertGlobalDiscount(String percentage, LocalDate from, LocalDate to, double id) throws NumberToHighException, NegativeNumberException, NumberFormatException, DateWrongOrderException, PersistenceDatabaseQueryException {
        double percentageDiscount = Double.valueOf(percentage);
        if (percentageDiscount > 100) {
            throw new NumberToHighException("The number inserted should not be higher than 100");
        }
        if (percentageDiscount < 0) {
            throw new NegativeNumberException("You can not insert negative numbers");
        }
        if (to.isBefore(from)) {
            throw new DateWrongOrderException("The end date is before the start date!");
        }
        DiscountGlobal discount = new DiscountGlobal(percentageDiscount, from, to, (int) id);
        financeManagerService.insertGlobalDiscount(discount);
    }

    public void insertPPK(Double price, Double percentage, Integer employee) {
        businessLogic.getPersistence().getFlightPriceService().insertPPK(price, percentage, employee);
    }

    public void deleteSelectedGlobalDiscount(DiscountGlobal discountGlobal) {
        financeManagerService.deleteSelectedGlobalDiscount(discountGlobal);
    }



    public boolean isValidDouble(String text) {

        try {
            Double.parseDouble(text);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public List<Double> getLatestPPK() {
        return businessLogic.getPersistence().getFlightPriceService().getLatestPPK();
    }

}
