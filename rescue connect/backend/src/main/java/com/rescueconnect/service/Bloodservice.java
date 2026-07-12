package com.rescueconnect.backend.service;

import com.rescueconnect.backend.dto.RequestBloodDTO;
import com.rescueconnect.backend.model.Donor;
import com.rescueconnect.backend.repository.DonorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DonorService {

    private final DonorRepository donorRepository;

    public DonorService(DonorRepository donorRepository) {
        this.donorRepository = donorRepository;
    }

    public Donor save(Donor donor) {
        return donorRepository.save(donor);
    }

    public List<Donor> getAll() {
        return donorRepository.findAll();
    }

    public List<Donor> findByBloodGroup(String group) {
        return donorRepository.findByBloodGroupIgnoreCase(group);
    }

    public Optional<Donor> findNearestDonor(RequestBloodDTO req) {
        return donorRepository.findByBloodGroupIgnoreCase(req.getBloodGroup())
                .stream()
                .min((a, b) -> {
                    double distA = dist(a.getLatitude(), a.getLongitude(), req.getLatitude(), req.getLongitude());
                    double distB = dist(b.getLatitude(), b.getLongitude(), req.getLatitude(), req.getLongitude());
                    return Double.compare(distA, distB);
                });
    }

    private double dist(double lat1, double lon1, double lat2, double lon2) {
        return Math.sqrt(Math.pow(lat2 - lat1, 2) + Math.pow(lon2 - lon1, 2));
    }
}
