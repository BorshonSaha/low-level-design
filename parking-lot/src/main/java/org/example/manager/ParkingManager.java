package org.example.manager;

import org.example.spot.ParkingSpot;
import org.example.vehicle.Vehicle;
import org.example.vehicle.VehicleSize;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingManager {
    private final Map<VehicleSize, List<ParkingSpot>> availableSpots;
    private final Map<Vehicle, ParkingSpot> vehicleToSpotMap;

    public ParkingManager(Map<VehicleSize, List<ParkingSpot>> availableSpots) {
        this.availableSpots = availableSpots;
        this.vehicleToSpotMap = new HashMap<>();
    }

    public ParkingSpot findSpotForVehicle(Vehicle vehicle) {
        VehicleSize vehicleSize = vehicle.getSize();

        // searching for smallest spot that can fit the vehicle
        for(VehicleSize size : VehicleSize.values()) {
            if(size.ordinal() >= vehicleSize.ordinal()) {
                List<ParkingSpot> spots = availableSpots.get(size);
                for(ParkingSpot spot : spots) {
                    if(spot.isAvailable()) {
                        return spot;
                    }
                }
            }
        }
        return null; // no suitable spot found
    }

    public ParkingSpot parkVehicle(Vehicle vehicle) {
        ParkingSpot spot = findSpotForVehicle(vehicle);

        if(spot != null) {
            spot.occupy(vehicle); // occupy spot for vehicle
            vehicleToSpotMap.put(vehicle, spot); // remove spot from available list
            availableSpots.get(spot.getSize()).remove(spot);
            return spot;
        }
        return null; // no spot found for this vehicle
    }

    public void unparkVehicle(Vehicle vehicle) {
        ParkingSpot spot = vehicleToSpotMap.remove(vehicle);
        if(spot != null) {
            spot.vacate();
            availableSpots.get(spot.getSize()).add(spot);
        }
    }
}
