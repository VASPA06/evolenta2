package org.example.location.service;

import org.example.location.configuration.AppConfiguration;
import org.example.location.entity.GeoData;
import org.example.location.model.Weather;
import org.example.location.repository.GeoDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class LocationService {
    @Autowired
    private GeoDataRepository repository;
    @Autowired
    private AppConfiguration configuration;
    public Weather redirectWeatherRequest(int id) {
        Optional<GeoData> geoDataOpt = repository.findById(id);
        GeoData geoData = geoDataOpt.get();
        RestTemplate restTemplate = configuration.getRestTemplate();
        String url = String.format("http://localhost:8083/weather?lat=%s&lon=%s",
                geoData.getLatitude(), geoData.getLongitude());
        return restTemplate.getForObject(url, Weather.class);
    }
    public List<GeoData> getLocation(@RequestParam(name = "location") String name) {
        return repository.findByName(name);
    }
    public GeoData save(GeoData geoData) {
        return repository.save(geoData);
    }
}
