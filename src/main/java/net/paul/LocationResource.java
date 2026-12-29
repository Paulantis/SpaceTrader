package net.paul;

public class LocationResource {
    private double localRichness;
    private int localStock;
    private int maxStock;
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

}
