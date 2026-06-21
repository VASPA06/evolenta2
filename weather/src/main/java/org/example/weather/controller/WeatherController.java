package org.example.weather.controller;

import org.example.weather.configuration.AppConfiguration;
import org.example.weather.entity.Weather;
import org.example.weather.model.Main;
import org.example.weather.model.Root;
import org.example.weather.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    @Autowired
    private WeatherRepository repository;
    @Autowired
    private AppConfiguration configuration;
    @Value("${appid}")
    String appId;
    @Value("${url.weather}")
    String urlWeather;
    @GetMapping()
    public Main getWeather(@RequestParam String lat, @RequestParam String lon) {
        String request = String.format("%s?lat=%s&lon=%s&units=metric&appid=%s", urlWeather, lat, lon, appId);
        return  configuration.getRestTemplate().getForObject(request, Root.class).getMain();
    }
    @PostMapping()
    public Weather save(@RequestBody Weather weather) {
        return repository.save(weather);
    }

}
