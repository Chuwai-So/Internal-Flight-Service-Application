package gui;

import businesslogic.BusinessLogic;

import java.util.function.Supplier;

public class GlobalDiscountCreationController {
    private final Supplier<SceneManager> sceneManagerSupplier;
    BusinessLogic businessLogic;

    public GlobalDiscountCreationController(Supplier<SceneManager> sceneManagerSupplier, BusinessLogic businessLogic) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.businessLogic = businessLogic;
    }
}
