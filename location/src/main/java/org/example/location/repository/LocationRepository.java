package org.example.location.repository;

import jakarta.transaction.Transactional;
import org.example.location.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LocationRepository extends JpaRepository<Location, Integer> {
    Optional<Location> findByName(String name);
    @Transactional
    void removeByName(String name);
}
