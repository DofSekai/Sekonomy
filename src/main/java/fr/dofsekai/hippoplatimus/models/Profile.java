package fr.dofsekai.hippoplatimus.models;

import java.util.UUID;

public class Profile {
    private final UUID uuid;
    private final String name;
    private int money;

    public Profile(final UUID uuid, final String name) {
        this.uuid = uuid;
        this.name = name;
        this.money = 0;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    public int getMoney() {
        return money;
    }

    public void setMoney(final int money) {
        this.money = money;
    }

    public void addMoney(final int money) {
        this.money += money;
    }
}
