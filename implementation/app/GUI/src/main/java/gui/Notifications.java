package gui;

public class Notifications {
    public static void notifyError(String error) {
        org.controlsfx.control.Notifications notifications = org.controlsfx.control.Notifications.create();
        notifications.text(error);
        notifications.showError();
    }

    public static void notifyWarning(String warning) {
        org.controlsfx.control.Notifications notifications = org.controlsfx.control.Notifications.create();
        notifications.text(warning);
        notifications.showWarning();
    }

    public static void notifyInformation(String information) {
        org.controlsfx.control.Notifications notifications = org.controlsfx.control.Notifications.create();
        notifications.text(information);
        notifications.showInformation();
    }

    public static void notifyConfirm(String confirm) {
        org.controlsfx.control.Notifications notifications = org.controlsfx.control.Notifications.create();
        notifications.text(confirm);
        notifications.showConfirm();
    }
}
