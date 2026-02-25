/**
 * created a class called EmailService that implements the NotificationMedium interface.
 * <p>
 * The purpose of this class is to provide a message to be sent via email to the user.
 * The send method is overridden to print a message indicating that an email is being sent with the provided message.
 * </p>
 * 
 * @author Jelfry Baez
 * @version 1.0
 */
public class EmailService implements NotificationMedium{
    /**
     * Sends a notification message to the user via email.
     * 
     * @param message - a message sent to the user via email.
     */
    @Override
    public void send(String message) {
        System.out.println("Sending Email with message: " + message);
    }
}