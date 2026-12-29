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
        Resource iron = new Resource(1, "Iron", 30);
        Resource copper = new Resource(2, "Copper", 30);
        Resource coal = new Resource(3, "Coal", 20);
        Resource titanium = new Resource(4, "Titanium", 80);
        Resource aluminum = new Resource(5, "Aluminum", 25);
        Resource plastic = new Resource(6, "Plastic", 15);

        LocationResource[] earthResources = {
                new LocationResource(2.0, 16, iron),
                new LocationResource(2.0, 16, copper),
                new LocationResource(1.0, 16, coal),
                new LocationResource(0.5, 4, titanium),
                new LocationResource(0.5, 8, aluminum),
                new LocationResource(2.5, 24, plastic),
        };
        LocationResource[] moonResources = {
                new LocationResource(2.5, 24, iron),
                new LocationResource(1.0, 8, copper),
                new LocationResource(0.0, 0, coal),
                new LocationResource(0.0, 0, plastic),
                new LocationResource(0.0, 0, aluminum),
                new LocationResource(1.0, 12, titanium)
        };
        LocationResource[] marsResources = {
                new LocationResource(4.0, 32, iron),
                new LocationResource(0.5, 4, copper),
                new LocationResource(1.0, 16, coal),
                new LocationResource(0.5, 4, titanium),
                new LocationResource(1.5, 24, aluminum),
                new LocationResource(0.5, 4, plastic),
        };
        LocationResource[] venusResources = {
                new LocationResource(1.0, 8, iron),
                new LocationResource(0.5, 4, copper),
                new LocationResource(1.0, 16, coal),
                new LocationResource(0.0, 0, titanium),
                new LocationResource(0.0, 0, aluminum),
                new LocationResource(2.0, 24, plastic),
        };

        LocationResource[] mercuryResources = {
                new LocationResource(0.0, 0, iron),
                new LocationResource(3.0, 32, copper),
                new LocationResource(1.0, 16, coal),
                new LocationResource(0.5, 8, aluminum),
                new LocationResource(0.0, 0, titanium),
                new LocationResource(0.5, 4, plastic),
        };


        Location earth = new Location("Earth", 1, 1.3, earthResources);
        Location moon = new Location("Moon", 2, 1.1, moonResources);
        Location mars = new Location("Mars", 3, 1.5, marsResources);
        Location venus = new Location("Venus", 4, 0.9, venusResources);
        Location mercury = new Location("Mercury", 5, 1.01, mercuryResources);

        Location[] locations = {earth, moon, mars, venus, mercury};
        for (int i = locations.length; i > 0; i--) {
            System.out.print(locations[i-1].getName() + " | " + locations[i-1].getId() + " | " + locations[i-1].getEconomicWealth() + " | ");
            LocationResource[] locationResources = locations[i-1].getResources();
            for (int r = locationResources.length; r > 0; r--) {
                System.out.print(locationResources[r-1].getResource().getName() + ", ");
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