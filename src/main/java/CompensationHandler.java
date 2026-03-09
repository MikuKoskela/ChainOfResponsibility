public class CompensationHandler extends Handler {
    @Override
    public String process(Message message) {
        if (message.type != Type.COMPENSATION) { return "."; }

        String content = message.content.toLowerCase();
        double amount = extractAmount(content);

        if (Double.isNaN(amount)) {
            return " Compensation: Rejected (no valid amount provided).";
        } else if (amount <= 100) {
            return " Compensation: Approved for €" + amount;
        } else if (amount <= 1000) {
            return " Compensation: Escalated for manual review (amount €" + amount + ")";
        } else {
            return " Compensation: Rejected (exceeds policy threshold).";
        }
    }

    private double extractAmount(String content) {
        int idx = content.indexOf("amount:");
        if (idx < 0) return Double.NaN;
        String tail = content.substring(idx + "amount:".length()).trim();
        StringBuilder num = new StringBuilder();
        for (char c : tail.toCharArray()) {
            if ((c >= '0' && c <= '9') || c == '.' || c == ',') {
                num.append(c == ',' ? '.' : c);
            } else {
                break;
            }
        }
        if (num.length() == 0) return Double.NaN;
        try { return Double.parseDouble(num.toString()); }
        catch (NumberFormatException e) { return Double.NaN; }
    }
}