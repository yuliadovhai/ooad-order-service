package ua.edu.ucu.apps.orders.mail;

/** A birthday letter. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String body = MailTemplate.greeting(client)
                + "\n\nHappy birthday! The whole flower shop wishes you a wonderful year."
                + "\nHere is 10% off your next bouquet.";
        return new Mail(client.getEmail(), "Happy birthday, " + client.getName() + "!", body);
    }
}
