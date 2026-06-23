package org.example.location.service;

import org.example.location.configuration.AppConfiguration;
import org.example.location.entity.Location;
import org.example.location.model.Weather;
import org.example.location.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class LocationService {

    @Autowired
    private LocationRepository repository;

    @Autowired
    private AppConfiguration configuration;
    @Value("${weather.url}")
    String weatherUrl;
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
    public Optional<Location> getWeather(String location) {
        return repository.findByName(location);
    }

    public Location save(Location location) {
        return repository.save(location);
    }
    public Weather redirectRequestWeather(@RequestParam String location) {
        Location geodata = repository.findByName(location).get();
        RestTemplate restTemplate = configuration.getRestTemplate();
        String url = String.format("http://%s/?lat=%s&lon=%s", weatherUrl, geodata.getLatitude(), geodata.getLongitude());
        return restTemplate.getForObject(url, Weather.class);
    }
}