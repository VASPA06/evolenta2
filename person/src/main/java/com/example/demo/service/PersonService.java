package com.example.demo.service;

import com.example.demo.configuration.PersonConfiguration;
import com.example.demo.entity.Person;
import com.example.demo.model.Weather;
import com.example.demo.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {
    @Autowired
    private PersonRepository repository;
    @Autowired
    private PersonConfiguration configuration;
    @Value("${location.url}")
    String locationUrl;
    private final String url = "http://location-service/weather?location=";
    public Optional<Person> findById(int id) {
        return  repository.findById(id);
    }
    public Person save(Person person) {
        return repository.save(person);
    }
    public Optional<Weather> getWeather(int id) {
        if (repository.existsById(id)) {
            String location = repository.findById(id).get().getLocation();
            var restTemplate = configuration.getRestTemplate();
            Weather weather = restTemplate.getForObject(url + location, Weather.class);
            return Optional.ofNullable(weather);
        }
        return Optional.empty();
    }
    public Optional<Person> update(int id, Person personDetails) {
        return repository.findById(id).map(existingPerson -> {
            existingPerson.setName(personDetails.getName());
            existingPerson.setLocation(personDetails.getLocation());
            return repository.save(existingPerson);
        });
    }
    public void deleteById(int id) {
        repository.deleteById(id);
    }
    public List<Person> findAll() {
        return repository.findAll();
    }

}