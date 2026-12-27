package bersihku;

public class WashFold extends ServiceItem {
    public static final double RATE_PER_KG = 5.00;
    private final double weightKg;

    public WashFold(double weightKg) throws InvalidInputException {
        super("Wash & Fold");
        if (weightKg <= 0 || weightKg > 30) {
            throw new InvalidInputException("Wash & Fold weight must be greater than 0 and not more than 30 kg per item.");
        }
        this.weightKg = weightKg;
    }

    public double getWeightKg() { return weightKg; }

    @Override
    public double calculateCharge() { return weightKg * RATE_PER_KG; }

    @Override
    public String getDescription() {
        return String.format("%s (%.2f kg)", getServiceName(), weightKg);
    }
}
