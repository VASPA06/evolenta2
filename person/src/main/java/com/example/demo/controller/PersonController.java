package com.example.demo.controller;

import com.example.demo.entity.Person;
import com.example.demo.model.Weather;
import com.example.demo.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.repository.PersonRepository;

import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/person")
public class PersonController {
    @Autowired
    private PersonService service;
    @GetMapping("/{id}")
    public Optional<Person> findById(@PathVariable int id) {
        return  service.findById(id);
    }
    @PostMapping
    public ResponseEntity<Person> save(@RequestBody Person person) {
        return service.save(person);
    }
    @GetMapping("{id}/weather")
    public ResponseEntity<Weather> getWeather(@PathVariable int id) {
        try {
            return new ResponseEntity<>(service.getWeather(id), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
