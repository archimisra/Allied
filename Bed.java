package model;

public class Bed {
    private int id;
    private String hospitalName;
    private String location;
    private int availableIcu;
    private double distanceKm;

    public Bed(int id, String hospitalName, String location, int availableIcu, double distanceKm) {
        this.id = id;
        this.hospitalName = hospitalName;
        this.location = location;
        this.availableIcu = availableIcu;
        this.distanceKm = distanceKm;
    }

    public int getId() { return id; }
    public String getHospitalName() { return hospitalName; }
    public String getLocation() { return location; }
    public int getAvailableIcu() { return availableIcu; }
    public double getDistanceKm() { return distanceKm; }

    @Override
    public String toString() {
        return String.format("Hospital: %s | Location: %s | ICU: %d | Distance: %.1f km",
                hospitalName, location, availableIcu, distanceKm);
    }
}