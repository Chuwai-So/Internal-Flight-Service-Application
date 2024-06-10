package gui;

import businesslogic.BusinessLogic;
import datarecords.Employee;
import datarecords.EmployeeRole;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import java.util.function.Supplier;

class HomeController implements Initializable {

    private final Supplier<SceneManager> sceneManagerSupplier;
    private final BusinessLogic businessLogic;

    @FXML
    private Button routeEmployeeManager;
    @FXML
    private Button routeBookingMenu;
    @FXML
    private Button routeDashboard;
    @FXML
    private Button routeFinance;
    @FXML
    private Button routeCustomers;
    @FXML
    private Button routeLogin;

    public HomeController(Supplier<SceneManager> sceneManagerSupplier, BusinessLogic businessLogic) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.businessLogic = businessLogic;
    }

    @FXML
    private void navigateToEmployeeManager() {
        sceneManagerSupplier.get().changeScene("employeeManager");
    }

    @FXML
    private void navigateToBookingMenu() {
        sceneManagerSupplier.get().changeScene("BookingMenu");
    }

    @FXML
    private void navigateToLogin() {
        sceneManagerSupplier.get().changeScene("login");
        businessLogic.getAuthenticationManager().logout();
    }

    @FXML
    private void navigateToDashboard() {
        sceneManagerSupplier.get().changeScene("Dashboard");
    }

    @FXML
    private void navigateToFinance() {
        sceneManagerSupplier.get().changeScene("financeMenu");
    }

    @FXML
    private void navigateToCustomer() { sceneManagerSupplier.get().changeScene("CustomerMenu");}

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Employee user = businessLogic.getAuthenticationManager().employee();
        if (user == null) {
            navigateToLogin();
            return;
        }

        routeEmployeeManager.setDisable(disabled(user, List.of(EmployeeRole.ADMIN)));
        routeBookingMenu.setDisable(disabled(user, List.of(EmployeeRole.AGENT, EmployeeRole.ADMIN)));
        routeDashboard.setDisable(disabled(user, List.of(EmployeeRole.MANAGER)));
        routeFinance.setDisable(disabled(user, List.of(EmployeeRole.SALES)));
        routeCustomers.setDisable(disabled(user, List.of(EmployeeRole.AGENT)));
        routeLogin.setDisable(false);
    }

    private static boolean disabled(Employee user, List<EmployeeRole> roles) {
        return user.roles.stream().noneMatch(roles::contains);
    }
}
