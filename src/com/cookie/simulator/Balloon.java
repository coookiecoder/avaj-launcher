package com.cookie.simulator;

import java.util.HashMap;
import java.util.Map;

public class Balloon extends Aircraft {
    private static final Map<String, String> messages = new HashMap<>() {{
        put("SUN", "Let's enjoy the good weather and take some pics.");
        put("RAIN", "Damn you rain! You messed up my balloon.");
        put("FOG", "Wait, I can't see the ground.");
        put("SNOW", "It's snowing. We're gonna crash.");
    }};

    Balloon(String name, Coordinates coordinates) {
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
                newLongitude += 2;
                newHeight += 4;
                break;
            case "RAIN":
                newHeight -= 5;
                break;
            case "FOG":
                newHeight -= 3;
                break;
            case "SNOW":
                newHeight -= 15;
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
