package bersihku;

public class Ironing extends ServiceItem {
    public static final double RATE_PER_PIECE = 2.50;
    private final int quantity;

    public Ironing(int quantity) throws InvalidInputException {
        super("Ironing");
        if (quantity <= 0) throw new InvalidInputException("Ironing quantity must be at least 1 piece.");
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
