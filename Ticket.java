public class Ticket {
    private int tokenNumber;
    private String name;
    private boolean isPriority;

    public Ticket(int tokenNumber, String name, boolean isPriority) {
        this.tokenNumber = tokenNumber;
        this.name = name;
        this.isPriority = isPriority;
    }

    public int getTokenNumber() {
        return tokenNumber;
    }

    public String getName() {
        return name;
    }

    public boolean isPriority() {
        return isPriority;
    }

    @Override
    public String toString() {
        String tag = isPriority ? " [PRIORITY]" : "";
        return "Token #" + tokenNumber + " - " + name + tag;
    }
}
