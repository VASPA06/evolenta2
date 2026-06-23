package org.example.location.controller;

import org.example.location.entity.Location;
import org.example.location.model.Weather;
import org.example.location.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/location")
public class LocationController {

    @Autowired
    private LocationService service;

    @GetMapping("/{id}/weather")
    public ResponseEntity<Weather> redirectWeatherRequestById(@PathVariable int id) {
        return service.redirectWeatherRequest(id)
                .map(weather -> new ResponseEntity<>(weather, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/weather")
    public ResponseEntity<Weather> redirectWeatherRequestByName(@RequestParam(name = "name") String name) {
        return service.redirectWeatherRequest(name)
                .map(weather -> new ResponseEntity<>(weather, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping(params = "name")
    public ResponseEntity<Location> getLocationByName(@RequestParam(name = "name") String name) {
        return service.getLocation(name)
                .map(location -> new ResponseEntity<>(location, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping
    public ResponseEntity<List<Location>> getAllLocations() {
        List<Location> locations = service.getAllLocations();
        if (locations.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(locations, HttpStatus.OK);
    }

    @PostMapping
    public Location save(@RequestBody Location geoData) {
        return service.save(geoData);
    }

    @PutMapping
    public ResponseEntity<Location> updateLocation(@RequestParam(name = "name") String name, @RequestBody Location location) {
        return service.updateLocationByName(name, location)
                .map(updatedLocation -> new ResponseEntity<>(updatedLocation, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping
    public void removeByName(@RequestParam(name = "name") String name) {
        service.removeByName(name);
    }
}