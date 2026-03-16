package com.cookie.simulator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Simulator {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java com.cookie.simulator.Simulator <scenario_file>");
            return;
        }

        String fileName = args[0];
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line = reader.readLine();
            if (line == null) {
                System.out.println("Error: Empty file.");
                return;
            }

            int simulationCount;
            try {
                simulationCount = Integer.parseInt(line.trim());
                if (simulationCount < 0) {
                    System.out.println("Error: Simulation count must be a non-negative integer.");
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: First line must be a positive integer.");
                return;
            }

            WeatherTower weatherTower = new WeatherTower();
            AircraftFactory factory = new AircraftFactory();
            List<Flyable> flyables = new ArrayList<>();

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\s+");
                if (parts.length != 5) {
                    System.out.println("Error: Invalid aircraft description: " + line);
                    return;
                }

                String type = parts[0];
                String name = parts[1];
                int longitude, latitude, height;
                try {
                    longitude = Integer.parseInt(parts[2]);
                    latitude = Integer.parseInt(parts[3]);
                    height = Integer.parseInt(parts[4]);

                    if (longitude < 0 || latitude < 0 || height < 0) {
                        System.out.println("Error: Coordinates and height must be positive: " + line);
                        return;
                    }
                    if (height > 100) height = 100;
                } catch (NumberFormatException e) {
                    System.out.println("Error: Invalid number format in aircraft description: " + line);
                    return;
                }

                Flyable flyable = factory.newAircraft(type, name, longitude, latitude, height);
                if (flyable == null) {
                    System.out.println("Error: Invalid aircraft type: " + type);
                    return;
                }
                flyables.add(flyable);
            }

            for (Flyable flyable : flyables) {
                flyable.registerTower(weatherTower);
            }

            for (int i = 0; i < simulationCount; i++) {
                weatherTower.changeWeather();
            }

            Logger.getInstance().close();

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
