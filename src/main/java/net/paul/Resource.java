package net.paul;

public class Resource {
    private int id;
    private String name;
    private int baseValue;
    private double criticalityValue;

    private static Resource[] all = new Resource[100];
    private static int count;

    Resource(int id, String name, int baseValue, double criticalityValue) {
        this.id = id;
        this.name = name;
        this.baseValue = baseValue;
        this.criticalityValue = criticalityValue;

        all[count] = this;
        count++;
    }

    static Resource[] getAll() {
        Resource[] result = new Resource[count];
        System.arraycopy(all, 0, result, 0, count);
        return result;
    }

    public String getName() {
        return name;
    }
}
