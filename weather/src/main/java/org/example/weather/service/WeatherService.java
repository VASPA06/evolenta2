package org.example.weather.service;

import org.example.weather.entity.Weather;
import org.example.weather.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Service
public class WeatherService {
    @Autowired
    private WeatherRepository repository;
    public Optional<Weather> getWeather(String lat, String lon) {
        double latitude = Double.parseDouble(lat);
        double longitude = Double.parseDouble(lon);
        return repository.findByLatitudeAndLongitude(latitude, longitude);
    }
    public Weather save(Weather weather) {
        return repository.save(weather);
    }
}
