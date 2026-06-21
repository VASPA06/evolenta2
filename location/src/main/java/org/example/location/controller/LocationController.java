package org.example.location.controller;

import org.example.location.configuration.AppConfiguration;
import org.example.location.entity.GeoData;
import org.example.location.model.Weather;
import org.example.location.repository.GeoDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Optional;

@RestController()
@RequestMapping("/location")
public class LocationController {
    @Autowired
    private GeoDataRepository repository;
    @Autowired
    private AppConfiguration configuration;
    @GetMapping("/{id}/weather")
    public Weather redirectWeatherRequest(@PathVariable int id) {
        Optional<GeoData> geoDataOpt = repository.findById(id);
        GeoData geoData = geoDataOpt.get();
        RestTemplate restTemplate = configuration.getRestTemplate();
        String url = String.format("http://localhost:8083/weather?lat=%s&lon=%s",
                geoData.getLatitude(), geoData.getLongitude());
        return restTemplate.getForObject(url, Weather.class);
    }
    @GetMapping
    public List<GeoData> getLocation(@RequestParam(name = "location") String name) {
        return repository.findByName(name);
    }
    @PostMapping
    public GeoData save(@RequestBody GeoData geoData) {
        return repository.save(geoData);
    }
}
