package week13.task01;

class PowerGridMonitor {
    boolean hasCapacity(int wattsNeeded) {
        return wattsNeeded <= 500;
    }

    int estimateWatts(int brightness) {
        return brightness * 2;
    }
}

class DimmerHardware {
    void setLevel(String roomId, int brightness, int kelvin) {
        System.out.println("  [Dimmer] " + roomId + " -> " + brightness + "% @ " + kelvin + "K");
    }
}

class RoomSensor {
    int readAmbientLux(String roomId) {
        return roomId.equalsIgnoreCase("living-room") ? 180 : 90;
    }

    boolean isOccupied(String roomId) {
        return !roomId.equalsIgnoreCase("garage");
    }
}
