package net.paul;

public class Location {
    private String name;
    private int id;
    private Ressource[] ressources;
    private double economicWealth;

    Location(String name, int id, double economicWealth) {
        this.name = name;
        this.id = id;
        this.economicWealth = economicWealth;
    }

    Location(String name, int id, double economicWealth, Ressource[] ressources) {
        this(name, id, economicWealth);
        this.ressources = ressources;
    }

    Location(String name, int id, double economicWealth, boolean anyRessource) {
        this(name, id, economicWealth);
        if (anyRessource) {
            this.ressources = Ressource.getAll();
        } else {
            this.ressources = new Ressource[0];
        }
    }



    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public Ressource[] getRessources() {
        return ressources;
    }

    public double getEconomicWealth() {
        return economicWealth;
    }

}
