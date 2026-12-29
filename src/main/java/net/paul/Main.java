package net.paul;

import java.util.InputMismatchException;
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

        try {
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
        } catch (Exception e) {
            System.out.println("Input denied - Value not allowed");
        }
    }

    static void createNewGame() {

        //Setup Ressources
        Resource iron = new Resource(1, "Iron", 30, 1.0);
        Resource copper = new Resource(2, "Copper", 30, 1.1);
        Resource coal = new Resource(3, "Coal", 20, 1.5);
        Resource titanium = new Resource(4, "Titanium", 80, 1.4);
        Resource aluminum = new Resource(5, "Aluminum", 25, 1.6);
        Resource plastic = new Resource(6, "Plastic", 15, 2.5);


        //Setup Locations
        Location earth = new Location("Earth", 1, 1.3, true);
        Location moon = new Location("Moon", 2, 1.1, new Resource[] {iron, copper, titanium});
        Location mars = new Location("Mars", 3, 1.5, new Resource[] {iron, copper, coal, aluminum, plastic, titanium});
        Location venus = new Location("Venus", 4, 0.9, new Resource[] {iron, titanium, plastic, coal});
        Location mercury = new Location("Mercury", 5, 1.01, new Resource[] {copper, plastic, coal, aluminum});


        //Setup Local Ressources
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


        //Location DEBUG
        Location[] locations = {earth, moon, mars, venus, mercury};
        for (int i = locations.length; i > 0; i--) {
            System.out.print(locations[i-1].getName() + " | " + locations[i-1].getId() + " | " + locations[i-1].getEconomicWealth() + " | ");
            Resource[] resources = locations[i-1].getRessources();
            for (int r = resources.length; r > 0; --r) {
                System.out.print(resources[r-1].getName());
                System.out.print(", ");
            }
            System.out.println(";");
        }


        //Setup Player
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