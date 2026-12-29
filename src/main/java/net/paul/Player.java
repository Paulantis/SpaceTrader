package net.paul;

public class Player {
    private int cargoSize;
    private Location currentPosition;
    private int money;

    private long time;
    private int day;

    long getTime() {
        return time;
    }

    int getDay() {
        return day;
    }

    void manageTime(int time) {
        this.time =+ time;
        while (this.time >= 360) {
            this.time =- 360;
            day++;
        }
    }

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
