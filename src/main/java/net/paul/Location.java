package net.paul;

public class Location {
    private String name;
    private int id;
    private double economicWealth;
    private LocationResource[] resources;
    private double x;
    private double y;

    Location(String name, int id, double economicWealth, LocationResource[] resources, double x, double y) {
        this.name = name;
        this.id = id;
        this.economicWealth = economicWealth;
        this.resources = resources;
        this.x = x;
        this.y = y;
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

    double getX() {
        return x;
    }

    double getY() {
        return y;
    }

}
