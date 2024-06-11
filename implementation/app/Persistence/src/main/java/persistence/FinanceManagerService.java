package persistence;

import datarecords.DiscountGlobal;
import datarecords.DiscountTimed;

import java.util.List;

public interface FinanceManagerService {

    public void insertTimedDiscount(DiscountTimed discountTimed) throws PersistenceDatabaseQueryException;

    public List<DiscountTimed> getCurrentTimedDiscounts();

    public void insertGlobalDiscount(DiscountGlobal discountGlobal) throws PersistenceDatabaseQueryException;

    public List<DiscountGlobal> getCurrentGlobalDiscounts();

    public void deleteSelectedGlobalDiscount(DiscountGlobal discountGlobal);

}
