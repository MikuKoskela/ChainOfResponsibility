import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Build the chain
        Handler chain = new CompensationHandler();
        chain.setNext(new ContactHandler())
                .setNext(new FeedBackHandler());

        // Sample messages
        List<Message> inbox = Arrays.asList(
                new Message(Type.COMPENSATION, "Late delivery, amount: 85.50", "tiina@example.com"),
                new Message(Type.COMPENSATION, "Damaged item, amount: 1200", "lasse@example.com"),
                new Message(Type.CONTACT, "Billing question about January invoice", "maria@example.com"),
                new Message(Type.CONTACT, "Bug report: app crashes on launch", "pekka@example.com"),
                new Message(Type.FEEDBACK, "Great service, thanks!", "mikko@example.com")
        );

        // Process
        for (Message m : inbox) {
            String result = chain.handle(m);
            System.out.println("Type=" + m.type + " | Result=" + result);
        }
    }
}