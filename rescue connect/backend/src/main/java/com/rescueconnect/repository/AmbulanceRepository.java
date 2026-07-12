package com.rescueconnect.backend.repository;

import com.rescueconnect.backend.model.Ambulance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AmbulanceRepository extends JpaRepository<Ambulance, Long> {

    // Get only available ambulances
    List<Ambulance> findByAvailable(boolean available);

    // Optional: search by driver contact
    Ambulance findByDriverPhone(String driverPhone);
}
