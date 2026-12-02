abstract class Membership {

    private final String id;
    private final String name;
    private final int months;

    private static int counter = 0;

    // Parameterized constructor
    public Membership(String name, int months) {

        if (months < 1 || months > 24) {
            throw new InvalidDurationException(
                "Invalid duration: " + months + " (allowed 1 to 24)"
            );
        }

        counter++;
        this.id = String.format("FC%03d", counter);
        this.name = name;
        this.months = months;
    }

    // Default one-month constructor
    public Membership(String name) {
        this(name, 1);
    }

    // Getter methods
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMonths() {
        return months;
    }

    // Abstract methods
    public abstract String type();

    protected abstract double monthlyFee();

    // Calculate total fee
    public double totalFee() {
        return monthlyFee() * months;
    }

    // Generate receipt
    public String receipt() {
        return id + " " + name + " " + type() + " "
            + months + " month(s) Rs. "
            + String.format("%.2f", totalFee());
    }

    // Static method
    public static int getCreated() {
        return counter;
    }
}
