/**
 * WhatsAppService class that implements the NotificationMedium interface to send and log messages through WhatsApp.
 * This Class uses the send method to help with sending messages through WhatsApp and printing the message being sent.
 * 
 * @author Jelfry Baez
 * @version 1.0
 */
public class WhatsAppService implements NotificationMedium {
    /**
     * this method sends message using WhatsApp service and prints message.
     * 
     * @param message - a string that was sent to the user through WhatsApp.
     */
    @Override
    public void send(String message) {
        System.out.println("[WhatsApp] Sending message:"+ message);
    }
}
