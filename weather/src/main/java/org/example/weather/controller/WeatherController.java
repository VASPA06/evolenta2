package org.example.weather.controller;

import org.example.weather.entity.Weather;
import org.example.weather.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    @Autowired
    private WeatherRepository repository;
    @GetMapping()
    public Optional<Weather> getWeather(@RequestParam String lat, @RequestParam String lon) {
        double latitude = Double.parseDouble(lat);
        double longitude = Double.parseDouble(lon);
        return repository.findByLatitudeAndLongitude(latitude, longitude);
    }
    @PostMapping()
    public Weather save(@RequestBody Weather weather) {
        return repository.save(weather);
    }

}
