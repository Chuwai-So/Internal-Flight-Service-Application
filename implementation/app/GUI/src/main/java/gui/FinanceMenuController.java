package gui;

import businesslogic.*;
import datarecords.DiscountGlobal;
import datarecords.DiscountTimed;
import datarecords.User;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import persistence.PersistenceDatabaseException;

import java.time.LocalDate;
import java.util.List;
import java.util.function.Supplier;

public class FinanceMenuController {
    private final Supplier<SceneManager> sceneManagerSupplier;
    BusinessLogic businessLogic;
    AuthenticationManager authenticationManager;

    FinanceManager financeManager;
    DiscountGlobal selectedDiscount;
    ObservableList<DiscountGlobal> currentGlobalDiscounts = FXCollections.observableArrayList();
    @FXML
    private TextField bcPercentField;

    @FXML
    private TableView<DiscountGlobal> discountTableView;

    @FXML
    private TextField earlyBirdMin;

    @FXML
    private TextField earlyBirdPercent;

    @FXML
    private TextField ecPriceField;

    @FXML
    private TextField lastMinuteMin;

    @FXML
    private TextField lastMinutePercent;

    @FXML
    private Label errorLabel;

    @FXML
    private Label discountErrorLabel;

    @FXML
    private Button saveGlobalDiscount;

    @FXML
    private Button savePPK;

    @FXML
    private Button secondaryButton;

    @FXML
    private TableColumn<?, ?> tableColumnFirstName;

    @FXML
    private Button globalDeleteButton;

    @FXML
    private TableColumn<DiscountGlobal, Integer> tableColumnId;

    @FXML
    private TableColumn<DiscountGlobal, Double> tableColumnPercentage;
    @FXML
    private TableColumn<DiscountGlobal, LocalDate> tableColumnFrom;
    @FXML
    private TableColumn<DiscountGlobal, LocalDate> tableColumnUntil;
    @FXML
    private TableColumn<DiscountGlobal, Integer> tableColumnEmployeeId;

    public FinanceMenuController(Supplier<SceneManager> sceneManagerSupplier, BusinessLogic businessLogic) {
        this.sceneManagerSupplier = sceneManagerSupplier;
        this.businessLogic = businessLogic;
        this.authenticationManager = businessLogic.getAuthenticationManager();
        this.financeManager = businessLogic.getFinanceManager();
    }

    @FXML
    private void switchToPrimary() {
        sceneManagerSupplier.get().changeScene("home");
    }

    @FXML
    private void switchToGlobalDiscountCreator() {
        sceneManagerSupplier.get().changeScene("GlobalDiscountCreator");
    }

    @FXML
    private void editTimedDiscounts() {
        discountErrorLabel.setStyle("-fx-text-fill: red;");
        User user = authenticationManager.user();
        if (earlyBirdPercent.getText().isEmpty() || earlyBirdMin.getText().isEmpty() || lastMinutePercent.getText().isEmpty() || lastMinuteMin.getText().isEmpty()) {
            discountErrorLabel.setText("Please fill out all the fields!");
            return;
        }
        try {
            financeManager.insertTimedDiscounts(earlyBirdPercent.getText(), earlyBirdMin.getText(), lastMinutePercent.getText(), lastMinuteMin.getText(), user.employee);
            discountErrorLabel.setStyle("-fx-text-fill: green;");
            discountErrorLabel.setText("saved!");
        } catch (NumberFormatException e) {
            discountErrorLabel.setText("Please only insert numbers");
        } catch (NegativeNumberException e) {
            discountErrorLabel.setText(e.getMessage());
        } catch (NumberToHighException e) {
            discountErrorLabel.setText(e.getMessage());
        } catch (PersistenceDatabaseException e) {
            discountErrorLabel.setText("Could not save the data!");
        }
    }

    @FXML
    public void initialize() {
        List<DiscountTimed> currentTimedDiscounts = financeManager.getCurrentTimedDiscounts();
        if (currentTimedDiscounts.isEmpty()) {
            earlyBirdPercent.clear();
            earlyBirdMin.clear();
            lastMinutePercent.clear();
            lastMinuteMin.clear();
        } else {
            earlyBirdPercent.setText("" + currentTimedDiscounts.get(0).percentage);
            earlyBirdMin.setText("" + currentTimedDiscounts.get(0).delta);
            lastMinutePercent.setText("" + currentTimedDiscounts.get(1).percentage);
            lastMinuteMin.setText("" + currentTimedDiscounts.get(1).delta);
        }

        tableColumnId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tableColumnPercentage.setCellValueFactory(new PropertyValueFactory<>("percentage"));
        tableColumnFrom.setCellValueFactory(new PropertyValueFactory<>("from"));
        tableColumnUntil.setCellValueFactory(new PropertyValueFactory<>("until"));
        tableColumnEmployeeId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));

        refresh();

        globalDeleteButton.setDisable(true);
        discountTableView.setOnMouseClicked(event -> {
            selectedDiscount = discountTableView.getSelectionModel().getSelectedItem();
            globalDeleteButton.setDisable(selectedDiscount == null);
        });

        errorLabel.setVisible(false);
        List<Double> ppk = financeManager.getLatestPPK();
        if (ppk.isEmpty()) {
            ecPriceField.clear();
            bcPercentField.clear();
        } else {
            ecPriceField.setText(String.valueOf(ppk.get(0)));
            bcPercentField.setText(String.valueOf(ppk.get(1)));
        }
    }

    public void refresh() {
        currentGlobalDiscounts.clear();
        currentGlobalDiscounts.addAll(financeManager.getCurrentGlobalDiscounts());
        discountTableView.setItems(currentGlobalDiscounts);
    }

    @FXML
    private void deleteSelectedGlobalDiscount() {
        financeManager.deleteSelectedGlobalDiscount(selectedDiscount);
        refresh();
        globalDeleteButton.setDisable(true);
    }

    @FXML
    private void handlePriceSettingsSave() {

        if (financeManager.checkInputFormat(ecPriceField.getText())
                && financeManager.checkInputFormat(bcPercentField.getText())) {
            errorLabel.setText("Price has been set!");
            errorLabel.setStyle("-fx-text-fill: green;");
            errorLabel.setVisible(true);
            financeManager.insertPPK(
                    Double.valueOf(ecPriceField.getText()),
                    Double.valueOf(bcPercentField.getText()),
                    1);

            System.out.println(ecPriceField.getText());
            System.out.println(bcPercentField.getText());

        } else {
            errorLabel.setText("Invalid value! Format: XX.xx");
            errorLabel.setStyle("-fx-text-fill: red;");
            errorLabel.setVisible(true);

        }
    }



    private boolean isValidDouble(String text) {

        try {
            Double.parseDouble(text);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
