package net.paul;

public class Player {
    private int cargoSize;
    private Location currentPosition;
    private int money;

    Player(Location currentPosition, int money) {
        this.currentPosition = currentPosition;
        this.money = money;
    }

    public Location getCurrentPosition() {
        return currentPosition;
    }

    public int getMoney() {
        return money;
    }

}
