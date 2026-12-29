package net.paul;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        createMainMenu();
    }

    static void createMainMenu() {
        System.out.println("\n\n\n\n\n");
        System.out.println("+---------------------SpaceMarket---------------------+\n");
        System.out.println("[1] Start Game");
        System.out.println("[2] Exit\n");
        System.out.print("-> ");

        switch (sc.nextInt()) {
            case 1:
                createNewGame();
                break;
            case 2:
                System.exit(0);
                break;
            default:
                System.out.println("Value not allowed");
        }
    }

    static void createNewGame() {
        Ressource iron = new Ressource(1, "Iron", 30, 1.0);
        Ressource copper = new Ressource(2, "Copper", 30, 1.1);
        Ressource coal = new Ressource(3, "Coal", 20, 1.5);
        Ressource titanium = new Ressource(4, "Titanium", 80, 1.4);
        Ressource aluminum = new Ressource(5, "Aluminum", 25, 1.6);
        Ressource plastic = new Ressource(6, "Plastic", 15, 2.5);

        Location earth = new Location("Earth", 1, 1.3, true);
        Location moon = new Location("Moon", 2, 1.1, new Ressource[] {iron, copper, titanium});
        Location mars = new Location("Mars", 3, 1.5, new Ressource[] {iron, copper, coal, aluminum, plastic, titanium});
        Location venus = new Location("Venus", 4, 0.9, new Ressource[] {iron, titanium, plastic, coal});
        Location mercury = new Location("Mercury", 5, 1.01, new Ressource[] {copper, plastic, coal, aluminum});

        LocationRessource[] earthRessources = {
                new LocationRessource(2.0, 16, iron),
                new LocationRessource(2.0, 16, copper),
                new LocationRessource(1.0, 16, coal),
                new LocationRessource(0.5, 4, titanium),
                new LocationRessource(0.5, 8, aluminum),
                new LocationRessource(2.5, 24, plastic),
        };
        LocationRessource[] moonRessources = {
                new LocationRessource(2.5, 24, iron),
                new LocationRessource(1.0, 8, copper),
                new LocationRessource(0.0, 0, coal),
                new LocationRessource(0.0, 0, plastic),
                new LocationRessource(0.0, 0, aluminum),
                new LocationRessource(1.0, 12, titanium)
        };
        LocationRessource[] marsRessources = {
                new LocationRessource(4.0, 32, iron),
                new LocationRessource(0.5, 4, copper),
                new LocationRessource(1.0, 16, coal),
                new LocationRessource(0.5, 4, titanium),
                new LocationRessource(1.5, 24, aluminum),
                new LocationRessource(0.5, 4, plastic),
        };
        LocationRessource[] venusRessources = {
                new LocationRessource(1.0, 8, iron),
                new LocationRessource(0.5, 4, copper),
                new LocationRessource(1.0, 16, coal),
                new LocationRessource(0.0, 0, titanium),
                new LocationRessource(0.0, 0, aluminum),
                new LocationRessource(2.0, 24, plastic),
        };

        LocationRessource[] mercuryRessources = {
                new LocationRessource(0.0, 0, iron),
                new LocationRessource(3.0, 32, copper),
                new LocationRessource(1.0, 16, coal),
                new LocationRessource(0.5, 8, aluminum),
                new LocationRessource(0.0, 0, titanium),
                new LocationRessource(0.5, 4, plastic),
        };

        Location[] locations = {earth, moon, mars, venus, mercury};
        for (int i = locations.length; i > 0; i--) {
            System.out.print(locations[i-1].getName() + " | " + locations[i-1].getId() + " | " + locations[i-1].getEconomicWealth() + " | ");
            Ressource[] ressources = locations[i-1].getRessources();
            for (int r = ressources.length; r > 0; --r) {
                System.out.print(ressources[r-1].getName());
                System.out.print(", ");
            }
            System.out.println(";");
        }

        Player player = new Player(earth, 100);

        controlScreen(player);
    }

    static void controlScreen(Player player) {
        System.out.println("\n\n\n\n\n");
        System.out.println("+---------------------" + player.getCurrentPosition().getName() + "---------------------+\n");
        System.out.println(player.getMoney() + "$\n");
        System.out.println("[1] Trade");
        System.out.println("[2] Travel");
        System.out.println("[3] Ship");
        System.out.println("[0] Exit");
        System.out.print("-> ");

        switch (sc.nextInt()) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 0:
                System.exit(0);
                break;
            default:
                System.out.println("Value not allowed!");
        }
    }

    static void travelScreen() {

    }

    static void tradeScreen() {

    }
}