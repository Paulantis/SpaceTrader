package net.paul;

public class Location {
    private String name;
    private int id;
    private Resource[] resources;
    private double economicWealth;

    Location(String name, int id, double economicWealth) {
        this.name = name;
        this.id = id;
        this.economicWealth = economicWealth;
    }

    Location(String name, int id, double economicWealth, Resource[] resources) {
        this(name, id, economicWealth);
        this.resources = resources;
    }

    Location(String name, int id, double economicWealth, boolean anyResource) {
        this(name, id, economicWealth);
        if (anyResource) {
            this.resources = Resource.getAll();
        } else {
            this.resources = new Resource[0];
        }
    }



    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public Resource[] getRessources() {
        return resources;
    }

    public double getEconomicWealth() {
        return economicWealth;
    }

}
