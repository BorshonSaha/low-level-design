package org.example.spot;

import org.example.vehicle.Vehicle;
import org.example.vehicle.VehicleSize;

public class OversizedSpot implements ParkingSpot {
    private int spotNumber;
    private Vehicle vehicle;

    @Override
    public boolean isAvailable() {
        return this.vehicle == null;
    }

    @Override
    public void occupy(Vehicle vehicle) {
        if(isAvailable()) {
            this.vehicle = vehicle;
        }
    }

    @Override
    public void vacate() {
        this.vehicle = null;
    }

    @Override
    public int getSpotNumber() {
        return spotNumber;
    }

    @Override
    public VehicleSize getSize() {
        return VehicleSize.LARGE;
    }
}
