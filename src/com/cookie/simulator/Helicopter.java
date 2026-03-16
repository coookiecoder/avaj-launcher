package com.cookie.simulator;

import java.util.HashMap;
import java.util.Map;

public class Helicopter extends Aircraft {
    private static final Map<String, String> messages = new HashMap<>() {{
        put("SUN", "This is hot.");
        put("RAIN", "It's raining. My rotor is making weird sounds.");
        put("FOG", "The rotor is cutting through the clouds.");
        put("SNOW", "My rotor is going to freeze!");
    }};

    Helicopter(String name, Coordinates coordinates) {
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
                newLongitude += 10;
                newHeight += 2;
                break;
            case "RAIN":
                newLongitude += 5;
                break;
            case "FOG":
                newLongitude += 1;
                break;
            case "SNOW":
                newHeight -= 12;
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
