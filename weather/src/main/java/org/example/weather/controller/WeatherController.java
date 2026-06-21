package org.example.weather.controller;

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
    private WeatherRepository repository;
    @Autowired
    private WeatherConfiguration configuration;
    @Value("${appid}")
    String appId;
    @Value("${url.weather}")
    String urlWeather;
    @GetMapping()
    @Cacheable(value = "weatherCache", key = "#lat + '_' + #lon")
    public Main getWeather(@RequestParam String lat, @RequestParam String lon) {
        String request = String.format("%s?lat=%s&lon=%s&units=metric&appid=%s", urlWeather, lat, lon, appId);
        return  configuration.getRestTemplate().getForObject(request, Root.class).getMain();
    }
    @PostMapping()
    public Weather save(@RequestBody Weather weather) {
        return repository.save(weather);
    }

}
