package org.example.location.service;

import org.example.location.configuration.AppConfiguration;
import org.example.location.entity.Location;
import org.example.location.model.Weather;
import org.example.location.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class LocationService {
    @Autowired
    private LocationRepository repository;
    @Autowired
    private AppConfiguration configuration;
    public Weather redirectWeatherRequest(int id) {
        Location geoData = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Location not found with id: " + id));

        RestTemplate restTemplate = configuration.getRestTemplate();
        String url = String.format("http://localhost:8083/weather?lat=%s&lon=%s",
                geoData.getLatitude(), geoData.getLongitude());

        return restTemplate.getForObject(url, Weather.class);
    }
    public Weather redirectWeatherRequest(String name) {
        Location geoData = repository.findByName(name)
                .orElseThrow(() -> new NoSuchElementException("Location not found by name " + name));
        RestTemplate restTemplate = configuration.getRestTemplate();
        String url = String.format("http://localhost:8083/weather?lat=%s&lon=%s",
                geoData.getLatitude(), geoData.getLongitude());
        return restTemplate.getForObject(url, Weather.class);
    }
    public Optional<Location> getLocation( String name) {
        return repository.findByName(name);
    }
    public List<Location> getAllLocations() {
        return repository.findAll();
    }
    public Location save(Location geoData) {
        return repository.save(geoData);
    }
    public Location updateLocationByName(String name, Location setLocation) {
        Optional<Location> locationOpt = repository.findByName(name);
        if (locationOpt.isPresent()) {
            Location location = locationOpt.get();
            location.setLongitude(setLocation.getLongitude());
            location.setLatitude(setLocation.getLatitude());
            repository.save(location);
        }
        else {
            throw new NoSuchElementException("Location not found");
        }
        return locationOpt.get();
    }

    public void removeByName(String name) {
        repository.removeByName(name);
    }
}
