/**
 * a interface called NotificationMedium.
 * <p>
 * This interface defines a method called send(String message) that takes a message as a parameter.
 * Once the message is taking as a parameter, it will be sent to the user through inheriting classes such as EmailService and SMSService.
 * </p>
 * 
 * @author Jelfry Baez
 * @version 1.0
 */

public interface NotificationMedium {
    /**
     * Sends a notification message to the user using a specific class that implements this interface.
     * 
     * @param message - a string that contains a message.
     */
    void send(String message);
}

