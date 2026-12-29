package net.paul;

public class Location {
    private String name;
    private int id;
    private double economicWealth;
    private LocationResource[] resources;

    Location(String name, int id, double economicWealth, LocationResource[] resources) {
        this.name = name;
        this.id = id;
        this.economicWealth = economicWealth;
        this.resources = resources;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    LocationResource[] getResources() {
        return resources;
    }

    public double getEconomicWealth() {
        return economicWealth;
    }

}
