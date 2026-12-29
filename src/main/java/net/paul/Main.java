/*
TODO:
-> RefinerySystem/Crafting
-> FuelSystem
-> Cargo/Upgrade system

FIXME:
-> Value is not allowed / Input Check
 */
package net.paul;

import java.time.LocalTime;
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
                new LocationResource(0.1, 0, coal),
                new LocationResource(0.1, 0, plastic),
                new LocationResource(0.1, 0, aluminum),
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
                new LocationResource(0.1, 0, titanium),
                new LocationResource(0.1, 0, aluminum),
                new LocationResource(2.0, 24, plastic),
        };

        LocationResource[] mercuryResources = {
                new LocationResource(0.1, 0, iron),
                new LocationResource(3.0, 32, copper),
                new LocationResource(1.0, 16, coal),
                new LocationResource(0.5, 8, aluminum),
                new LocationResource(0.1, 0, titanium),
                new LocationResource(0.5, 4, plastic),
        };


        Location earth = new Location("Earth", 1, 1.3, earthResources, -0.14, 0.97);
        Location moon = new Location("Moon", 2, 1.1, moonResources, -0.1425, 0.9705);
        Location mars = new Location("Mars", 3, 1.5, marsResources, -1.32, 0.96);
        Location venus = new Location("Venus", 4, 0.9, venusResources, -0.67, 0.26);
        Location mercury = new Location("Mercury", 5, 1.01, mercuryResources, -0.02, -0.46);

        Location[] locations = {earth, moon, mars, venus, mercury};

        //Calculate Initial Value & Demand

        for (int i = locations.length; i > 0; i--) {
            LocationResource[] resources = locations[i-1].getResources();
            for (int j = resources.length; j > 0; j--) {
                resources[j-1].calcDemand(resources[j-1].getLocalStock(), resources[j-1].getMaxStock(), resources[j-1].getLocalRichness());
                resources[j-1].calcValue(resources[j-1].getDemand(), resources[j-1].getLocalRichness(), resources[j-1].getResource().getBaseValue(), locations[i-1].getEconomicWealth());
            }
        }

        for (int i = locations.length; i > 0; i--) {
            System.out.print(locations[i-1].getName() + " | " + locations[i-1].getId() + " | " + locations[i-1].getEconomicWealth() + " | ");
            LocationResource[] locationResources = locations[i-1].getResources();
            for (int r = locationResources.length; r > 0; r--) {
                System.out.print(locationResources[r-1].getResource().getName() + " " + locationResources[r-1].getValue() + " " + locationResources[r-1].getDemand() + ", ");
            }
            System.out.println(";");

        }

        Player player = new Player(earth, 100);

        controlScreen(player, locations);
    }

    static void controlScreen(Player player, Location[] locations) {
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
                travelScreen(player, locations);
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

    static void travelScreen(Player player, Location[] locations) {
        System.out.println("\n\n\n\n\n");
        System.out.println("+---------------------" + player.getCurrentPosition().getName() + "---------------------+\n");

        int i = locations.length;

        for (int j = 0; j < i; j++) {
            if ((j + 1) != player.getCurrentPosition().getId()) {
                System.out.println("[" + (j + 1) + "]" + locations[j].getName());
            } else {
                System.out.println("[" + "●" + "]" + "Your Location");
            }
        }
        System.out.print("-> ");

        int input = sc.nextInt();

        for (int j = locations.length; j > 0; j--) {
            if (input != player.getCurrentPosition().getId()) {
                if (input == j) {
                    player.setCurrentPosition(locations[j - 1]);
                    travelTimeScreen(player, locations[j], locations);
                }
            } else {
                controlScreen(player, locations);
            }
        }
    }

    static void travelTimeScreen(Player player, Location destination, Location[] locations) {
        double travelTime = player.calcTravelTime(player.calcDistancefromPosition(destination), player.getSpeed());
        System.out.println("Travel Initiated");

        double startTime = System.currentTimeMillis()/1000;
        int estimatedArrivalTime = (int) Math.round(startTime + travelTime);
        int remainingTravelTime = (int) Math.round(travelTime);

        while ((System.currentTimeMillis()/1000) < estimatedArrivalTime) {
            System.out.println(remainingTravelTime);
            remainingTravelTime -= 1;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        controlScreen(player, locations);
    }



    static void tradeScreen() {

    }

    void runEconomicRecalculation() {

    }

    void runStockRebalancing() {

    }
}