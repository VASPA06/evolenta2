package org.example.location.controller;

import org.example.location.entity.Location;
import org.example.location.model.Weather;
import org.example.location.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController()
@RequestMapping("/location")
public class LocationController {
    @Autowired
    private LocationService service;
    @GetMapping("/{id}/weather")
    public ResponseEntity<Weather> redirectWeatherRequestById(@PathVariable int id) {
        try {
            Weather weather = service.redirectWeatherRequest(id);
            return new ResponseEntity<>(weather,HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/weather")
    public ResponseEntity<Weather> redirectWeatherRequestByName(@RequestParam(name = "name") String name) {
        try {
            Weather weather = service.redirectWeatherRequest(name);
            return new ResponseEntity<>(weather,HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping
    public ResponseEntity<?> getLocations(@RequestParam(name = "name", required = false) String name) {
        if (name != null) {
            return service.getLocation(name)
                    .map(l -> new ResponseEntity<>(l, HttpStatus.OK))
                    .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
        }
        return ResponseEntity.ok(service.getAllLocations());
    }
    @PostMapping
    public Location save(@RequestBody Location geoData) {
        return service.save(geoData);
    }

    @PutMapping()
    public ResponseEntity<Location> updateLocation(@RequestParam(name = "name") String name, @RequestBody Location location) {
        try {
            return  new ResponseEntity<>(service.updateLocationByName(name, location), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping()
    public void removeByName(@RequestParam(name = "name") String name) {
        service.removeByName(name);
    }
}
