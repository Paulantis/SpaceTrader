package net.paul;

import java.util.HashMap;

public class Resource {
    private int id;
    private String name;
    private int baseValue;
    private static Resource[] all = new Resource[100];
    private static int count;

    Resource(int id, String name, int baseValue) {
        this.id = id;
        this.name = name;
        this.baseValue = baseValue;

        all[count] = this;
        count++;
    }

    static Resource[] getAll() {
        Resource[] result = new Resource[count];
        System.arraycopy(all, 0, result, 0, count);
        return result;
    }

    String getName() {
        return name;
    }

    int getBaseValue() {
        return baseValue;
    }

    int getId() {
        return id;
    }


}
