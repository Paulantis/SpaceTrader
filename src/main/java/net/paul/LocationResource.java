package net.paul;

public class LocationResource {
    private double localRichness;
    private double richnessFactor;
    private double localStock;
    private int maxStock = 64;
    private Resource resource;
    private double demand;
    private int value;
    private boolean available;


    LocationResource(double localRichness, int localInitialStock, Resource resource) {
        this.localRichness = localRichness;
        this.localStock = localInitialStock;
        this.resource = resource;
        this.richnessFactor = 1.0 / Math.sqrt(Math.max(0.1, localRichness));
    }

    Resource getResource() {
        return resource;
    }

    boolean getAvailable() {
        if (localStock >= 1) {
            return true;
        }
        return false;
    }

    double getDemand() {
        return demand;
    }

    int getValue() {
        return value;
    }

    double getLocalRichness() {
        return localRichness;
    }

    int getLocalStock() {
        return (int) Math.floor(localStock);
    }

    void setLocalStock(double stock) {
        this.localStock = Math.clamp(stock, 0, maxStock);
    }

    int getMaxStock() {
        return maxStock;
    }

    void calcDemand() {
        this.demand = 0.5 + Math.clamp((double) (maxStock - localStock) / maxStock, 0.0, 1.0);
    }

    void calcValue(double economicWealth) {
        this.value = Math.max(1, (int) Math.round(resource.getBaseValue() * demand * economicWealth * richnessFactor));
    }

}
