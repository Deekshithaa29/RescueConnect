package com.rescueconnect.backend.repository;

import com.rescueconnect.backend.model.NutritionReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NutritionReportRepository extends JpaRepository<NutritionReport, Long> {
    List<NutritionReport> findByUserId(Long userId);
}
