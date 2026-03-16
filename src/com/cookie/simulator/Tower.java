package com.cookie.simulator;

import java.util.ArrayList;
import java.util.List;

public class Tower {
    private List<Flyable> observers = new ArrayList<>();

    public void register(Flyable flyable) {
        observers.add(flyable);
        Logger.getInstance().log("Tower says: " + flyable.getIdentifier() + " registered to weather tower.");
    }

    public void unregister(Flyable flyable) {
        observers.remove(flyable);
        Logger.getInstance().log("Tower says: " + flyable.getIdentifier() + " unregistered from weather tower.");
    }

    protected void conditionsChanged() {
        List<Flyable> copy = new ArrayList<>(observers);
        for (Flyable flyable : copy) {
            flyable.updateConditions();
        }
    }
}
