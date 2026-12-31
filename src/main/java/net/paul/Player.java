package net.paul;

import java.util.HashMap;

public class Player {
    private int cargoSize = 20;
    private Location currentPosition;
    private int money;
    private double speed = 0.05;

    private static HashMap<Resource, Integer> cargo = new HashMap<>();

    Player(Location currentPosition, int money) {
        this.currentPosition = currentPosition;
        this.money = money;
    }

    Location getCurrentPosition() {
        return currentPosition;
    }
    void setCurrentPosition(Location position) {
        currentPosition = position;
    }

    int getMoney() {
        return money;
    }

    void addMoney(int amount) {
        this.money += amount;
    }

    void removeMoney(int amount) {
        this.money -= amount;
    }

    double getSpeed() {
        return speed;
    }

    double calcDistancefromPosition(Location targetLocation) {
        double dx = targetLocation.getX() - getCurrentPosition().getX();
        double dy = targetLocation.getY() - getCurrentPosition().getY();

        return Math.hypot(dx, dy);
    }

    double calcTravelTime(double distance, double speed) {
        if (speed <= 0) {
            return Double.POSITIVE_INFINITY;
        }
        return distance / speed;
    }

    int getAmount(Resource resource) {
        return cargo.getOrDefault(resource, 0);
    }

    int getUsedCargo() {
        int used = 0;
        for (int amount : cargo.values()) {
            used += amount;
        }
        return used;
    }

    int getFreeCargo() {
        return cargoSize - getUsedCargo();
    }

    int getCargoSize() {
        return cargoSize;
    }

    boolean addCargo(Resource resource, int amount) {
        if (amount != 0) {
            if (amount <= getFreeCargo()) {
                cargo.put(resource, getAmount(resource) + amount);
                return true;
            } else {
                System.out.println("Not enough Space to store Cargo");
            }
        } else {
            System.out.println("Amount can not be 0");
        }
        return false;
    }

    boolean removeCargo(Resource resource, int amount) {
        if (amount != 0) {
            if (amount <= getAmount(resource)) {
                cargo.put(resource, getAmount(resource) - amount);
                return true;
            } else {
                System.out.println("Amount exceeds your stock");
            }
        } else {
            System.out.println("Amount can not be 0");
        }
        return false;
    }
}
