package org.example.location.controller;

import org.example.location.configuration.AppConfiguration;
import org.example.location.entity.GeoData;
import org.example.location.model.Weather;
import org.example.location.repository.GeoDataRepository;
import org.example.location.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Optional;

@RestController()
@RequestMapping("/location")
public class LocationController {
    @Autowired
    private LocationService service;
    @GetMapping("/{id}/weather")
    public Weather redirectWeatherRequest(@PathVariable int id) {
        return service.redirectWeatherRequest(id);
    }
    @GetMapping
    public List<GeoData> getLocation(@RequestParam(name = "location") String name) {
        return service.getLocation(name);
    }
    @PostMapping
    public GeoData save(@RequestBody GeoData geoData) {
        return service.save(geoData);
    }
}
