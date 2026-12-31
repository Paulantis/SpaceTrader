package net.paul;


import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    enum GameState {
        START_MENU,
        LOCATION_MENU,
        TRAVEL_MENU,
        TRAVELING,
        TRADE_MENU,
        TRADING,
        BUY,
        SELL,
        SHIP_MENU,
        CARGO_MENU,
        EXIT
    }

    static GameState state;
    static Location[] locations;
    static Player player;
    static Location pendingDestination;
    static LocationResource pendingTrade;
    static int REBALANCE_CONST = 10;
    static double CONSUMPTION_RATE = 0.008;

    private static final long NANOS_PER_SECOND = 1_000_000_000L;

    static void run() {
        while (state != GameState.EXIT) {
            state = switch (state) {
                case START_MENU -> handleStartMenu();
                case LOCATION_MENU -> handleLocationMenu();
                case TRAVEL_MENU -> handleTravelMenu();
                case TRAVELING -> handleTravel();
                case TRADE_MENU -> handleTradeMenu();
                case TRADING -> handleTrade();
                case BUY -> handleBuy();
                case SELL -> handleSell();
                case SHIP_MENU -> handleShipMenu();
                case CARGO_MENU -> handleCargoMenu();
                default -> throw new IllegalStateException("Unexpected value: " + state);
            };
        }
    }

    public static void main(String[] args) {
        state = GameState.START_MENU;
        run();
    }

    static GameState handleStartMenu() {
        System.out.println("+---------------------SpaceMarket---------------------+\n");
        System.out.println("[1] Start Game");
        System.out.println("[0] Exit\n");
        System.out.print("-> ");

        switch (sc.nextInt()) {
            case 1:
                createNewGame();
                return GameState.LOCATION_MENU;
            case 0:
                return GameState.EXIT;
            default:
                System.out.println("Value not allowed");
                return GameState.START_MENU;
        }
    }

    static void createNewGame() {
        Resource iron = new Resource(1, "Iron", 30);
        Resource copper = new Resource(2, "Copper", 30);
        Resource coal = new Resource(3, "Coal", 20);
        Resource titanium = new Resource(4, "Titanium", 50);
        Resource aluminum = new Resource(5, "Aluminum", 25);
        Resource plastic = new Resource(6, "Plastic", 15);

        LocationResource[] earthResources = {
                new LocationResource(2.0, 16, iron),
                new LocationResource(2.0, 16, copper),
                new LocationResource(1.0, 16, coal),
                new LocationResource(0.5, 8, aluminum),
                new LocationResource(0.5, 4, titanium),
                new LocationResource(2.5, 24, plastic),
        };
        LocationResource[] moonResources = {
                new LocationResource(2.5, 24, iron),
                new LocationResource(1.0, 8, copper),
                new LocationResource(0.0, 0, coal),
                new LocationResource(0.0, 0, aluminum),
                new LocationResource(1.0, 12, titanium),
                new LocationResource(0.0, 0, plastic)
        };
        LocationResource[] marsResources = {
                new LocationResource(4.0, 32, iron),
                new LocationResource(0.5, 4, copper),
                new LocationResource(1.0, 16, coal),
                new LocationResource(1.5, 24, aluminum),
                new LocationResource(0.5, 4, titanium),
                new LocationResource(0.5, 4, plastic),
        };
        LocationResource[] venusResources = {
                new LocationResource(1.0, 8, iron),
                new LocationResource(0.5, 4, copper),
                new LocationResource(1.0, 16, coal),
                new LocationResource(0.0, 0, aluminum),
                new LocationResource(0.0, 0, titanium),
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


        Location earth = new Location("Earth", 1, 1.3, earthResources, -0.14, 0.97);
        Location moon = new Location("Moon", 2, 1.1, moonResources, -0.1425, 0.9705);
        Location mars = new Location("Mars", 3, 1.5, marsResources, -1.32, 0.96);
        Location venus = new Location("Venus", 4, 0.9, venusResources, -0.67, 0.26);
        Location mercury = new Location("Mercury", 5, 1.01, mercuryResources, -0.02, -0.46);

        locations = new Location[]{earth, moon, mars, venus, mercury};

        //Calculate Initial Value & Demand

        runEconomicCalculation();

        //DEBUG: ecoCALCULATION

        debugEconomics();

        player = new Player(earth, 100);
    }


    static GameState handleLocationMenu() {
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
                return GameState.TRADE_MENU;
            case 2:
                return GameState.TRAVEL_MENU;
            case 3:
                return GameState.SHIP_MENU;
            case 0:
                return GameState.EXIT;
            default:
                System.out.println("Value not allowed!");
                return GameState.LOCATION_MENU;
        }
    }

    static GameState handleTravelMenu() {
        System.out.println("\n\n\n\n\n");
        System.out.println("+---------------------" + player.getCurrentPosition().getName() + "---------------------+\n");

        int i = locations.length;

        for (int j = 0; j < i; j++) {
            if ((j + 1) != player.getCurrentPosition().getId()) {
                System.out.println("[" + (j + 1) + "] " + locations[j].getName());
            } else {
                System.out.println("[" + "●" + "]" + "Your Location");
            }
        }
        System.out.println("[0] Back");
        System.out.print("-> ");

        int input = sc.nextInt();

        for (int j = locations.length; j > 0; j--) {
            if (input != player.getCurrentPosition().getId()) {
                if (input == j) {

                    pendingDestination = locations[j-1];
                    return GameState.TRAVELING;
                } else  if (input == 0) return GameState.LOCATION_MENU;
            }
        }

        System.out.println("Travel could either not be started or failed to finish!");
        return GameState.LOCATION_MENU;
    }

    static GameState handleTravel() {
        if (pendingDestination == null) return GameState.LOCATION_MENU;

        double travelTime = player.calcTravelTime(player.calcDistancefromPosition(pendingDestination), player.getSpeed());

        if (!Double.isFinite(travelTime) || travelTime < 0) return GameState.LOCATION_MENU;

        System.out.println("Travel Initiated");

        long durationNanos = Math.round(travelTime * NANOS_PER_SECOND);
        long estimatedArrivalTime = System.nanoTime() + durationNanos;

        while (true) {
            long remainingNanos = estimatedArrivalTime - System.nanoTime();
            if (remainingNanos <= 0) {
                break;
            }

            long remainingTravelTime = (long) Math.ceil(remainingNanos / (double) NANOS_PER_SECOND);
            System.out.println(remainingTravelTime + "s");

            long remainingMillis = remainingNanos / 1_000_000L;
            long sleepMillis = Math.clamp(remainingMillis, 1L, 1000L);

            try {
                Thread.sleep(sleepMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }

        player.setCurrentPosition(pendingDestination);
        pendingDestination = null;

        System.out.println(travelTime);

        runStockRebalancing(travelTime);
        runEconomicCalculation();

        debugEconomics();

        System.out.println("Travel was completed successfully!");
        return GameState.LOCATION_MENU;
    }



    static GameState handleTradeMenu() {
        System.out.println("\n\n\n\n\n");
        System.out.println("+---------------------Trade---------------------+\n");
        System.out.println(player.getMoney() + "$\n");
        System.out.println("   | Resource | Price/Unit | Available | Cargo");

        int i = 1;

        for (LocationResource res : player.getCurrentPosition().getResources()) {
            System.out.println("[" + i++ + "] " + res.getResource().getName() + " | " + res.getValue() + "$ | " + res.getLocalStock() + "/" + res.getMaxStock() + " | " + player.getAmount(res.getResource()));
        }

        System.out.println("[0] Back");

        System.out.print("-> ");

        i = 1;

        int input = sc.nextInt();
        for (LocationResource res : player.getCurrentPosition().getResources()) {
            if (input == i) {
                pendingTrade = res;
                System.out.println("Trading " + i);
                return GameState.TRADING;
            } else if (input == 0) return GameState.LOCATION_MENU;
            i++;
        }

        return GameState.EXIT;
    }

    static GameState handleTrade() {
        System.out.println("\n\n\n\n\n");
        System.out.println("+---------------------Trading---------------------+\n");
        System.out.println(player.getMoney() + "$\n");

        System.out.println("Trading: " + pendingTrade.getResource().getName() + "\n");

        System.out.println("[1] Buy");
        System.out.println("[2] Sell");
        System.out.println("[0] Back");
        System.out.print("-> ");

        switch (sc.nextInt()) {
            case 1:
                return GameState.BUY;
            case 2:
                return GameState.SELL;
            case 0:
                return GameState.TRADE_MENU;
            default:
                System.out.println("Value is not allowed");
                return GameState.TRADING;
        }
    }

    static GameState handleBuy() {
        System.out.println("\n\n\n\n\n");
        System.out.println("+---------------------Buy---------------------+\n");
        System.out.println(player.getMoney() + "$\n");

        System.out.println("Buying: " + pendingTrade.getResource().getName() + "\n");

        System.out.println("Choose an amount to buy | Free Cargo space: " + player.getFreeCargo());
        System.out.print("-> ");

        int amount = sc.nextInt();
        int price = pendingTrade.getValue() * amount;

        if (handleTradeFinish(amount, price)) {
            if (player.addCargo(pendingTrade.getResource(), amount)) {
                if ((player.getMoney() - price) >= 0) {
                    player.removeMoney(price);
                    pendingTrade = null;
                    System.out.println("Trade was successful");
                } else System.out.println("You can not afford that!");
            }
            return GameState.LOCATION_MENU;
        }

        return GameState.TRADE_MENU;
    }

    static GameState handleSell() {
        System.out.println("\n\n\n\n\n");
        System.out.println("+---------------------Sell---------------------+\n");
        System.out.println(player.getMoney() + "$\n");

        System.out.println("Selling: " + pendingTrade.getResource().getName() + "\n");

        System.out.println("Choose an amount to sell | Available amount: " + player.getAmount(pendingTrade.getResource()));
        System.out.print("-> ");

        int amount = sc.nextInt();
        int reward = (int) Math.round(((pendingTrade.getValue() * amount)/100.0)*90.0);

        if (handleTradeFinish(amount, reward)) {
            if (player.removeCargo(pendingTrade.getResource(), amount)) {
                player.addMoney(reward);
                pendingTrade = null;
                System.out.println("Trade was successful");
            }
            return GameState.LOCATION_MENU;
        }

        return GameState.TRADE_MENU;
    }

    static boolean handleTradeFinish(int amount, int money) {
        System.out.println("\n\n\n\n\n");
        System.out.println("+---------------------Confirm Trade---------------------+\n");
        System.out.println(player.getMoney() + "$\n");

        System.out.println("Trading: " + amount + "X " + pendingTrade.getResource().getName() + " for " + money + "$\n" );

        System.out.println("[1] Confirm");
        System.out.println("[0] Back");
        System.out.print("-> ");

        switch (sc.nextInt()) {
            case 1:
                return true;
            case 0:
                return false;
            default:
                System.out.println("Value not allowed");
                return false;
        }
    }

    static GameState handleShipMenu() {
        System.out.println("\n\n\n\n\n");
        System.out.println("+---------------------Ship---------------------+\n");
        System.out.println(player.getMoney() + "$\n");

        System.out.println("[1] Cargo");
        System.out.println("[0] Back");
        System.out.print("-> ");

        switch (sc.nextInt()) {
            case 1:
                return GameState.CARGO_MENU;
            case 0:
                return GameState.LOCATION_MENU;
            default:
                System.out.println("Value not allowed");
                return GameState.SHIP_MENU;
        }

    }

    static GameState handleCargoMenu() {
        System.out.println("\n\n\n\n\n");
        System.out.println("+---------------------Cargo---------------------+\n");
        System.out.println(player.getMoney() + "$\n");

        System.out.println("Free Cargo space: " + player.getFreeCargo() + "/" + player.getCargoSize());

        for (LocationResource res : player.getCurrentPosition().getResources()) {
            int amount = player.getAmount(res.getResource());
            if (amount != 0) {
                System.out.println(res.getResource().getName() + " | " + amount);
            }
        }

        System.out.println("[0] Back");
        System.out.print("-> ");

        if (sc.nextInt() == 0) {
            return GameState.SHIP_MENU;
        }
        System.out.println("Value not allowed");
        return GameState.CARGO_MENU;
    }

    
    static void runEconomicCalculation() {
        for (int i = locations.length; i > 0; i--) {
            LocationResource[] resources = locations[i-1].getResources();
            for (int j = resources.length; j > 0; j--) {
                resources[j-1].calcDemand();
                resources[j-1].calcValue(locations[i-1].getEconomicWealth());
            }
        }
    }

    static void runStockRebalancing(double travelTime) {
        for (Location location : locations) {
            for (LocationResource res : location.getResources()) {
                double production;
                if (res.getLocalRichness() > 0.1) {
                    production = res.getLocalRichness() * (travelTime / REBALANCE_CONST);
                } else production = 0;
                double consumption = res.getLocalStock() * CONSUMPTION_RATE * travelTime;
                res.setLocalStock(res.getLocalStock() + production - consumption);
            }
        }
    }

    static void debugEconomics() {
        for (Location location : locations) {
            System.out.print(location.getName() + ": ");
            for (LocationResource res : location.getResources()) {
                System.out.print(res.getResource().getName() + " : " + res.getLocalStock() + "/" + res.getMaxStock() + " | ");
            }
            System.out.println();
        }

        for (int i = locations.length; i > 0; i--) {
            System.out.print(locations[i-1].getName() + " | " + locations[i-1].getId() + " | " + locations[i-1].getEconomicWealth() + " | ");
            LocationResource[] locationResources = locations[i-1].getResources();
            for (int r = locationResources.length; r > 0; r--) {
                System.out.print(locationResources[r-1].getResource().getName() + " " + locationResources[r-1].getValue() + " " + locationResources[r-1].getDemand() + ", ");
            }
            System.out.println(";");

        }
    }
}