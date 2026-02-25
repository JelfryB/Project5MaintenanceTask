import java.util.ArrayList; // importing this to use ArrayList
/**
 * This class called AlertSystem is reliable for sendinng alerts to users through Email or SMS. 
 * It uses the NotificationMedium interface and ArrayList to send and log the messages sent to the users.
 * 
 * @author Jelfry Baez
 * @version 1.0
 */
public class AlertSystem {
    /**
     * Two private instance variables declared in the AlertSystem class: NotificationMedium medium and ArrayList<String> log.
     * 
     */
    private NotificationMedium medium;
    private ArrayList<String> log;

    public AlertSystem() {
        /**
         * The constructor initializes the log variable as a new ArrayList of Strings.
         * 
         */
        log = new ArrayList<>();
    }

    public void setMedium(NotificationMedium medium) {
        /**
         * This method setMedium takes a object from NotificationMedium as a parameter and assigns it.
         * 
         * @param this.medium
         */
        this.medium = medium;
    }

    public void printLog () {
        /**
         * This method helps with printing the log of the messages being sent.
         * 
         * @prints the log of sent messages and alerts.
         */
        System.out.println("Alert Log:");
        for (String entry : log) {
            System.out.println("- " + entry);
        }
    }

    public void notifyUser(String message) {
        /**
         * <p>
         * the notifyUser method takes a String message as a parameter,
         * sends it using the current NotificationMedium,
         * and adds the message to the log.
         * </p>
         * 
         * @param message - a string that contains a message to be sent to the user.
         */
        medium.send(message);
        log.add(message);
    }

    public static void main(String[] args) {
        /**
         * The main method creates an instance of AlertSystem, and sets the medium to EmailService and SMSService.
         * Then it calls the notifyUser method to send alerts and prints the log of sent messages and alerts.
         * 
         * @param alerts - an instance of AlertSystem to send alerts and log messages.
         * @prints the log of sent messages and alerts.
         */
        AlertSystem alerts = new AlertSystem();

        alerts.setMedium(new EmailService()); //using the EmailService class to send an email alert.
        alerts.notifyUser("This is an email alert!");

        alerts.setMedium(new SMSService()); //using the SMSService class to send an SMS alert.
        alerts.notifyUser("This is an SMS alert!");

        alerts.setMedium(new WhatsAppService());
        alerts.notifyUser("This is a WhatsApp alert!");

        alerts.printLog();
    }


}