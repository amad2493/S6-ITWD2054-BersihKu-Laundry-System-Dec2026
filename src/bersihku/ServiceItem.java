package bersihku;

public abstract class ServiceItem {
    private final String serviceName;

    protected ServiceItem(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getServiceName() { return serviceName; }
    public abstract double calculateCharge();
    public abstract String getDescription();
}
