package model;

public class BloodRequest {
    private int id;
    private String patientName;
    private String bloodGroup;
    private int units;
    private String hospital;

    public BloodRequest(int id, String patientName, String bloodGroup, int units, String hospital) {
        this.id = id;
        this.patientName = patientName;
        this.bloodGroup = bloodGroup;
        this.units = units;
        this.hospital = hospital;
    }

    // Overloaded constructor for quick requests
    public BloodRequest(String bloodGroup) {
        this.patientName = "Emergency Patient";
        this.bloodGroup = bloodGroup;
        this.units = 2;
        this.hospital = "City Hospital";
    }

    public int getId() { return id; }
    public String getPatientName() { return patientName; }
    public String getBloodGroup() { return bloodGroup; }
    public int getUnits() { return units; }
    public String getHospital() { return hospital; }

    @Override
    public String toString() {
        return String.format("Patient: %s | Blood Group: %s | Units: %d | Hospital: %s",
                patientName, bloodGroup, units, hospital);
    }
}
