/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.demo.service;

import com.example.demo.entity.Person;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.print.attribute.standard.Media;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 *
 * @author user
 */
@RestController
@RequestMapping("/service")
public class ServiceController {

    private static Map<Integer, Person> persons = new HashMap<Integer, Person>();
    
    
    @GetMapping(value = "getAllPersonsInJOSN", produces = {MediaType.APPLICATION_JSON_VALUE})
    public List<Person> getAllPersonsInJSON() {
        return new ArrayList <Person>(persons.values());
    }
    
    @GetMapping(value = "/getAllPersonsInXML", produces = {MediaType.APPLICATION_XML_VALUE})
    public List<Person> getAllPersonsInXML() {
        return new ArrayList <Person>(persons.values());
    }
    
    @PutMapping(value =  "/getAllPersonsInJOSN", consumes = {MediaType.APPLICATION_JSON_VALUE}, produces = {MediaType.APPLICATION_JSON_VALUE})
    public Person actualizarPerson(@PathVariable int id, @RequestBody Person person) {
        person.setId(id);
        persons.put(id, person);
        return person;
    }
    
    @PostMapping(value = "/getAllPersonsInJOSN", consumes = {MediaType.APPLICATION_JSON_VALUE}, produces = {MediaType.APPLICATION_JSON_VALUE})
    public List<Person> crearPerson(@RequestBody Person person) {
        int newId = persons.size() + 1;
        person.setId(newId);
        persons.put(newId, person);
        return new ArrayList<Person>(persons.values());
    }
    
    static {

        int count = 0;

        for (int i = 0; i < 10; i++) {

            Person person = new Person();

            int id = i + 1;

            count++;

            person.setId(id);

            person.setFullName("My wonder person " + id);

            person.setAge(new Random().nextInt(40) + 1);

            person.setSalario(person.getAge() * 700 / 3);


            persons.put(id, person);

        }
      

    }
    

}
