package nhom_8_CMP184.vaccination.controller;

import nhom_8_CMP184.vaccination.entity.Person;
import nhom_8_CMP184.vaccination.repository.PersonRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    // CREATE
    @PostMapping
    public Person create(@RequestBody Person person) {
        return personRepository.save(person);
    }

    // READ ALL
    @GetMapping
    public List<Person> getAll() {
        return personRepository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Person getById(@PathVariable Long id) {
        return personRepository.findById(id).orElse(null);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        personRepository.deleteById(id);
    }
}