package org.example.location.repository;

import org.example.location.entity.GeoData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GeoDataRepository extends JpaRepository<GeoData, Integer> {
    List<GeoData> findByName(String name);
}
