package net.paul;

public class LocationResource {
    private double localRichness;
    private int localStock;
    private int maxStock = 64;
    private Resource resource;
    private double stabilityFactor = 1.0;
    private double demand;
    private int value;


    LocationResource(double localRichness, int localInitialStock, Resource resource) {
        this.localRichness = localRichness;
        this.localStock = localInitialStock;
        this.resource = resource;
    }

    Resource getResource() {
        return resource;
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
        return localStock;
    }

    int getMaxStock() {
        return maxStock;
    }

    void calcDemand(int localStock, int maxStock, double localRichness) {
        this.demand = (maxStock - localStock)/localRichness;
    }

    void calcValue(double demand, double localRichness, int baseValue, double economicWealth) {
        this.value = (int) Math.round((baseValue * (demand + economicWealth))/localRichness);
    }

}
