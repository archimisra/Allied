package service;

import model.Bed;
import java.util.List;
import java.util.stream.Collectors;

public class EmergencyService {

    // Filter beds that have available ICU and sort them by nearest distance using Streams
    public List<Bed> findNearestAvailableBeds(List<Bed> allBeds) {
        return allBeds.stream()
                .filter(bed -> bed.getAvailableIcu() > 0) // Lambda filter
                .sorted((b1, b2) -> Double.compare(b1.getDistanceKm(), b2.getDistanceKm())) // Lambda sort
                .collect(Collectors.toList());
    }
}