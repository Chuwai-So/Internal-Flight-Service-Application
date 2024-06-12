package gui;

import businesslogic.BusinessLogic;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.io.IOException;

public class GUIApp extends Application {

    private static final String INITIAL_VIEW = "login";
    private BusinessLogic businessLogic;
    private SceneManager sceneManager;
    private final Callback<Class<?>, Object> controllerFactory = (Class<?> c)
            -> {

        return switch (c.getName()) {
            case "gui.HomeController" -> new HomeController(this::getSceneManager, businessLogic);
            case "gui.LoginController" -> new LoginController(this::getSceneManager, businessLogic);
            case "gui.EmployeeManagerController" ->
                    new EmployeeManagerController(this::getSceneManager, businessLogic.getEmployeeManager());
            case "gui.EmployeeManagerCreateController" ->
                    new EmployeeManagerCreateController(this::getSceneManager, businessLogic.getEmployeeManager());
            case "gui.EmployeeManagerEditController" ->
                    new EmployeeManagerEditController(this::getSceneManager, businessLogic.getEmployeeManager());
            case "gui.ErrorController" -> new ErrorController(this::getSceneManager);
            case "gui.DashboardController" ->
                    new DashboardController(this::getSceneManager, businessLogic.getDashboardManager());
            case "gui.FinanceMenuController" -> new FinanceMenuController(this::getSceneManager, businessLogic);
            case "gui.CreateBookingController" ->
                    new CreateBookingController(this::getSceneManager, businessLogic.getFlightManager(), businessLogic.getAirportManager(), businessLogic.getBookingManager(), businessLogic.getTicketManager(), businessLogic.getClientManager());
            case "gui.BookingMenuController" ->
                    new BookingMenuController(this::getSceneManager, businessLogic.getBookingManager());
            case "gui.BookingEditController" ->
                    new BookingEditController(this::getSceneManager, businessLogic.getBookingManager());
            case "gui.GlobalDiscountCreationController" ->
                    new GlobalDiscountCreationController(this::getSceneManager, businessLogic);
            case "gui.CustomerController" ->
                    new CustomerController(this::getSceneManager, businessLogic.getClientManager());
            default -> null;
        };
    };

    public GUIApp(BusinessLogic businessLogic) {
        this.businessLogic = businessLogic;
    }

    /**
     * Normally, a JavaFX application has a main method that invokes the
     * launch() method. Since we want to instantiate the GUIApp ourselves,
     * in order to be able to inject a link to the Business Logic, we have to
     * rewrite the initialization process. This method is meant for invocation
     * from the assembler. It will trigger the initialization of the JavaFX
     * Toolkit. From a GUI test context, typically the init() method will be
     * invoked with 'false' as parameter, since the JavaFXToolkit doesn't need
     * to be initialized in that case.
     *
     * @return GUIApp
     */
    public GUIApp show() {
        return init(null);
    }

    GUIApp init(String testView) {
        if (testView == null) {
            Platform.startup(() -> {
            });

            sceneManager = new SceneManager(controllerFactory, INITIAL_VIEW);

            Platform.runLater(() -> {
                Stage stage = new Stage();
                try {
                    start(stage);
                } catch (IOException ex) {
                    throw new IllegalStateException(ex);
                }
            });
        } else {
            sceneManager = new SceneManager(controllerFactory, testView);
        }

        return this;
    }

    @Override
    public void start(Stage stage) throws IOException {
        stage.setTitle("Airline Information System");
        stage.getIcons().add(new Image("https://static-00.iconduck.com/assets.00/airplane-icon-2048x2048-q1curgv0.png"));
        sceneManager.displayOn(stage, 615, 430);
    }

    public SceneManager getSceneManager() {
        return sceneManager;
    }
}
