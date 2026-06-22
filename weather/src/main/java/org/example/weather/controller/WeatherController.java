package org.example.weather.controller;

import org.example.weather.entity.Weather;
import org.example.weather.repository.WeatherRepository;
import org.example.weather.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    @Autowired
    private WeatherService service;
    @GetMapping()
    public Optional<Weather> getWeather(@RequestParam String lat, @RequestParam String lon) {
        return service.getWeather(lat, lon);
    }
    @PostMapping()
    public Weather save(@RequestBody Weather weather) {
        return service.save(weather);
    }

}
