package controller;

import service.PersonService;
import entity.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/person")
public class PersonController {
    @Autowired
    PersonService service;
    @GetMapping("/{id}")
    public Optional<Person> findById(@PathVariable int id) {
        return  service.findById(id);
    }
    @PostMapping
    public ResponseEntity<Person> save(@RequestBody Person person) {
        return service.save(person);
    }
}
