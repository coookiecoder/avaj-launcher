package com.cookie.simulator;

public class Aircraft extends Flyable {
    protected long id;
    protected String name;
    protected Coordinates coordinates;
    private static long idCounter = 0;

    protected Aircraft(String name, Coordinates coordinates) {
        this.name = name;
        this.coordinates = coordinates;
        this.id = nextId();
    }

    private static long nextId() {
        return ++idCounter;
    }

    @Override
    public void updateConditions() {}

    protected String getIdentifier() {
        return this.getClass().getSimpleName() + "#" + name + "(" + id + ")";
    }
}
