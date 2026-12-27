package bersihku;

public class DryCleaning extends ServiceItem {
    public static final double RATE_PER_PIECE = 12.00;
    private final int quantity;

    public DryCleaning(int quantity) throws InvalidInputException {
        super("Dry Cleaning");
        if (quantity <= 0) throw new InvalidInputException("Dry Cleaning quantity must be at least 1 piece.");
        this.quantity = quantity;
    }

    public int getQuantity() { return quantity; }

    @Override
    public double calculateCharge() { return quantity * RATE_PER_PIECE; }

    @Override
    public String getDescription() {
        return String.format("%s (%d piece(s))", getServiceName(), quantity);
    }
}
