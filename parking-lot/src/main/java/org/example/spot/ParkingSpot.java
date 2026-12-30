package org.example.spot;

import org.example.vehicle.Vehicle;
import org.example.vehicle.VehicleSize;

public interface ParkingSpot {
    boolean isAvailable();

    void occupy(Vehicle vehicle);

    void vacate();

    int getSpotNumber();

    VehicleSize getSize();
}
