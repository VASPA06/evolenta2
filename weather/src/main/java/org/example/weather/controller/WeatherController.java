package org.example.weather.controller;

import org.example.weather.service.WeatherService;
import org.springframework.cache.annotation.Cacheable;
import org.example.weather.configuration.WeatherConfiguration;
import org.example.weather.entity.Weather;
import org.example.weather.model.Main;
import org.example.weather.model.Root;
import org.example.weather.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    @Autowired
    private WeatherService service;
    @GetMapping()
    public Main getWeather(@RequestParam String lat, @RequestParam String lon) {
        return service.getWeather(lat, lon);
    }
    @PostMapping()
    public Weather save(@RequestBody Weather weather) {
        return service.save(weather);
    }

}
