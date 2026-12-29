package net.paul;

public class Ressource {
    private int id;
    private String name;
    private int baseValue;
    private double criticalityValue;

    private static Ressource[] all = new Ressource[100];
    private static int count;

    Ressource(int id, String name, int baseValue, double criticalityValue) {
        this.id = id;
        this.name = name;
        this.baseValue = baseValue;
        this.criticalityValue = criticalityValue;

        all[count] = this;
        count++;
    }

    static Ressource[] getAll() {
        Ressource[] result = new Ressource[count];
        System.arraycopy(all, 0, result, 0, count);
        return result;
    }

    public String getName() {
        return name;
    }
}
