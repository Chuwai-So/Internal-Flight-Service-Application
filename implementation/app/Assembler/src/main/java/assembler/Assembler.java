package assembler;

import businesslogic.BusinessLogic;
import businesslogic.BusinessLogicFactory;
import gui.GUIApp;
import persistence.Persistence;
import persistence.PersistenceFactory;

public class Assembler {

    public static void main(String[] args) {

        Persistence persistence = PersistenceFactory.getImplementation();
        BusinessLogic businesslogic = BusinessLogicFactory.getImplementation(persistence);

        new GUIApp(businesslogic).show();
    }
}
