package com.cookie.simulator;

import java.util.HashMap;
import java.util.Map;

public class JetPlane extends Aircraft {
    private static final Map<String, String> messages = new HashMap<>() {{
        put("SUN", "It's sunny, let's fly fast.");
        put("RAIN", "It's raining. Better watch out for lightings.");
        put("FOG", "Wait, I can't see anything!");
        put("SNOW", "OMG! Winter is coming!");
    }};

    JetPlane(String name, Coordinates coordinates) {
        super(name, coordinates);
    }

    @Override
    public void updateConditions() {
        String weather = weatherTower.getWeather(this.coordinates);
        Logger.getInstance().log(getIdentifier() + ": " + messages.get(weather));

        int newLongitude = this.coordinates.getLongitude();
        int newLatitude = this.coordinates.getLatitude();
        int newHeight = this.coordinates.getHeight();

        switch (weather) {
            case "SUN":
                newLatitude += 10;
                newHeight += 2;
                break;
            case "RAIN":
                newLatitude += 5;
                break;
            case "FOG":
                newLatitude += 1;
                break;
            case "SNOW":
                newHeight -= 7;
                break;
        }

        if (newHeight > 100) newHeight = 100;

        if (newHeight <= 0) {
            newHeight = 0;
            this.coordinates = new Coordinates(newLongitude, newLatitude, newHeight);
            Logger.getInstance().log(getIdentifier() + " landing.");
            weatherTower.unregister(this);
        } else {
            this.coordinates = new Coordinates(newLongitude, newLatitude, newHeight);
        }
    }
}
