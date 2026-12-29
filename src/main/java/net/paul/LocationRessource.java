package net.paul;

public class LocationRessource {
    private double localRichness;
    private int localStock;
    private int maxStock;
    private Ressource ressource;
    private double stabilityFactor = 1.0;
    private double demand;


    LocationRessource (double localRichness, int localStock, Ressource ressource) {
        this.localRichness = localRichness;
        this.localStock = localStock;
        this.ressource = ressource;
    }

}
