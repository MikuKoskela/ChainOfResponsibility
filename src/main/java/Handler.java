
public abstract class Handler {
    private Handler next;

    public Handler setNext(Handler next) {
        this.next = next;
        return next; // fluent API
    }

    // Return "." if you can't handle it
    public abstract String process(Message message);

    public String handle(Message message) {
        String result = process(message);
        if (!".".equals(result)) {
            return result;
        }
        if (next != null) {
            return next.handle(message);
        }
        // Fallback
        return "No handler available for type: " + message.type;
    }
}
