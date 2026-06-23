package org.example.location.service;

import org.example.location.configuration.AppConfiguration;
import org.example.location.entity.Location;
import org.example.location.model.Weather;
import org.example.location.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class LocationService {

    @Autowired
    private LocationRepository repository;

    @Autowired
    private AppConfiguration configuration;

    public Optional<Weather> redirectWeatherRequest(int id) {
        try {
            Location geoData = repository.findById(id)
                    .orElseThrow();

            RestTemplate restTemplate = configuration.getRestTemplate();
            String url = String.format("http://localhost:8083/weather?lat=%s&lon=%s",
                    geoData.getLatitude(), geoData.getLongitude());

            return Optional.ofNullable(restTemplate.getForObject(url, Weather.class));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public Optional<Weather> redirectWeatherRequest(String name) {
        try {
            Location geoData = repository.findByName(name)
                    .orElseThrow();

            RestTemplate restTemplate = configuration.getRestTemplate();
            String url = String.format("http://localhost:8083/weather?lat=%s&lon=%s",
                    geoData.getLatitude(), geoData.getLongitude());

            return Optional.ofNullable(restTemplate.getForObject(url, Weather.class));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public Optional<Location> getLocation(String name) {
        return repository.findByName(name);
    }

    public List<Location> getAllLocations() {
        return repository.findAll();
    }

    public Location save(Location geoData) {
        return repository.save(geoData);
    }

    public Optional<Location> updateLocationByName(String name, Location setLocation) {
        try {
            Location location = repository.findByName(name).orElseThrow();
            location.setLongitude(setLocation.getLongitude());
            location.setLatitude(setLocation.getLatitude());
            return Optional.of(repository.save(location));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public void removeByName(String name) {
        repository.removeByName(name);
    }
}