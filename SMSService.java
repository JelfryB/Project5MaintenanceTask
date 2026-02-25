/**
 * SMSService class that implements the NotificationMedium interface, which defines the send method to send a message through SMS.
 * <p>
 * This class provides an implementation of a send method to send a message through SMS,
 * When called in the main method it will print the message.
 * </p>
 * 
 * @author Jelfry Baez
 * @version 1.0
 */
public class SMSService implements NotificationMedium{
    /**
     * This method sends a notification message to the user via SMS.
     * 
     * @param message - a message sent to the user via SMS.
     */
    @Override
    public void send(String message) {
        System.out.println("Sending SMS with message: " + message);
    }
}