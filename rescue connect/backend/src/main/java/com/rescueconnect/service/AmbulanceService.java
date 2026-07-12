package com.rescueconnect.backend.service;

import com.rescueconnect.backend.dto.RequestAmbulanceDTO;
import com.rescueconnect.backend.model.Ambulance;
import com.rescueconnect.backend.repository.AmbulanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AmbulanceService {

    private final AmbulanceRepository ambulanceRepository;

    public AmbulanceService(AmbulanceRepository ambulanceRepository) {
        this.ambulanceRepository = ambulanceRepository;
    }

    public List<Ambulance> getAllAmbulances() {
        return ambulanceRepository.findAll();
    }

    public Ambulance saveAmbulance(Ambulance ambulance) {
        return ambulanceRepository.save(ambulance);
    }

    public Optional<Ambulance> findNearestAmbulance(RequestAmbulanceDTO request) {
        return ambulanceRepository.findAll()
                .stream()
                .filter(Ambulance::isAvailable)
                .min((a, b) -> {
                    double distA = distance(a.getLatitude(), a.getLongitude(), request.getLatitude(), request.getLongitude());
                    double distB = distance(b.getLatitude(), b.getLongitude(), request.getLatitude(), request.getLongitude());
                    return Double.compare(distA, distB);
                });
    }

    private double distance(double lat1, double lon1, double lat2, double lon2) {
        return Math.sqrt(Math.pow(lat2 - lat1, 2) + Math.pow(lon2 - lon1, 2));
    }
}
