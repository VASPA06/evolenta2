package org.example.location.controller;

import org.example.location.entity.Location;
import org.example.location.model.Weather;
import org.example.location.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@RestController
public class WeatherController {

    @Autowired
    private LocationService service;
    @Autowired
    private RestTemplate restTemplate;
    @Value("${weather.url}")
    String weatherUrl;

    @GetMapping
    public Weather getWeather(@RequestParam String location) {
        return service.redirectRequestWeather(location);
    }

    @PostMapping
    public Location save(@RequestBody Location geodata) {
        return service.save(geodata);
    }

}