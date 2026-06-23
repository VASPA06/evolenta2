package com.example.demo.service;

import com.example.demo.configuration.PersonConfiguration;
import com.example.demo.entity.Person;
import com.example.demo.model.Weather;
import com.example.demo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestTemplate;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class PersonService {
    @Autowired
    private PersonRepository repository;
    @Autowired
    private PersonConfiguration configuration;
    public Optional<Person> findById(int id) {
        return  repository.findById(id);
    }
    public ResponseEntity<Person> save(Person person) {
        return repository.findById(person.getId()).isPresent()
                ? new ResponseEntity(repository.findById(person.getId()), HttpStatus.BAD_REQUEST)
                : new ResponseEntity<>(repository.save(person), HttpStatus.CREATED);
    }
    public Weather getWeather(int id) {
        if (repository.existsById(id)) {
            String location = repository.findById(id).get().getLocation();
            var restTemplate = configuration.getRestTemplate();
            Weather weather = restTemplate.getForObject("http://localhost:8083/location/weather?name=" + location, Weather.class);
            return weather;
        }
        throw new NoSuchElementException("Not person by id:" + id);
    }
    public Iterable<Person> findAll() {
        return repository.findAll();
    }

}