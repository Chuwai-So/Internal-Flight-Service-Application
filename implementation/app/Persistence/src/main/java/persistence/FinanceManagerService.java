package persistence;

import datarecords.DiscountGlobal;
import datarecords.DiscountTimed;

import java.util.List;

public interface FinanceManagerService {

    public void insertTimedDiscount(DiscountTimed discountTimed);

    public List<DiscountTimed> getCurrentTimedDiscounts();

    public void insertGlobalDiscount(DiscountGlobal discountGlobal);

    public List<DiscountGlobal> getCurrentGlobalDiscounts();

}
