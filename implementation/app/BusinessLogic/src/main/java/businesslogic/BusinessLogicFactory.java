package businesslogic;

import persistence.Persistence;

public interface BusinessLogicFactory {

    static BusinessLogic getImplementation(Persistence persistence) {
        return new BusinessLogicImpl(persistence);
    }

}
