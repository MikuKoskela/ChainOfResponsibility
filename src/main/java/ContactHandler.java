public class ContactHandler extends Handler {
    @Override
    public String process(Message message) {
        if (message.type != Type.CONTACT) { return "."; }

        String c = message.content.toLowerCase();
        String dept;
        if (c.contains("billing") || c.contains("invoice")) {
            dept = "Billing";
        } else if (c.contains("technical") || c.contains("bug") || c.contains("error")) {
            dept = "Technical Support";
        } else if (c.contains("sales") || c.contains("price") || c.contains("quote")) {
            dept = "Sales";
        } else {
            dept = "Customer Service";
        }
        return " Contact request forwarded to " + dept + " (sender: " + message.email + ")";
    }
}