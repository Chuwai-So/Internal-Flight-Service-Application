package gui;

import javafx.fxml.FXML;

import java.io.IOException;
import java.util.function.Supplier;

class PrimaryController {

    private final Supplier<SceneManager> sceneManagerSupplier;

    public PrimaryController(Supplier<SceneManager> sceneManagerSupplier) {
        this.sceneManagerSupplier = sceneManagerSupplier;
    }

    @FXML
    private void switchToEmpManagerMenu() throws IOException {
        sceneManagerSupplier.get().changeScene("employeeManagerMenu");
    }
}
