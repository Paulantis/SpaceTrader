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
        Location earth = new Location("Earth", 1);
        Location moon = new Location("Moon", 2);
        Location mars = new Location("Mars", 3);
        Location venus = new Location("Venus", 4);
        Location mercury = new Location("Mercury", 5);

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
}