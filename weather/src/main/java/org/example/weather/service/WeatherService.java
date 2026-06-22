package org.example.weather.service;

import org.example.weather.configuration.WeatherConfiguration;
import org.example.weather.entity.Weather;
import org.example.weather.model.Main;
import org.example.weather.model.Root;
import org.example.weather.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
@Service
public class WeatherService {
    @Autowired
    private WeatherRepository repository;
    @Autowired
    private WeatherConfiguration configuration;
    @Value("${appid}")
    String appId;
    @Value("${url.weather}")
    String urlWeather;

    @Cacheable(value = "weatherCache", key = "#lat + '_' + #lon")
    public Main getWeather(String lat, String lon) {
        String request = String.format("%s?lat=%s&lon=%s&units=metric&appid=%s", urlWeather, lat, lon, appId);
        return  configuration.getRestTemplate().getForObject(request, Root.class).getMain();
    }

    public Weather save(Weather weather) {
        return repository.save(weather);
    }

}
