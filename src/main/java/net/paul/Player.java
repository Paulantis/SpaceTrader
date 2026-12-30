package net.paul;

public class Player {
    private int cargoSize;
    private Resource[] cargo = new Resource[cargoSize];
    private Location currentPosition;
    private int money;
    private double speed = 0.05;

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

}
