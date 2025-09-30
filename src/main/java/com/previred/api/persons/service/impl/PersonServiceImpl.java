package com.previred.api.persons.service.impl;

import com.previred.api.persons.dto.PersonDto;
import com.previred.api.persons.exeption.PersonNotFoundException;
import com.previred.api.persons.model.Person;
import com.previred.api.persons.repository.PersonRepository;
import com.previred.api.persons.service.IPersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonServiceImpl implements IPersonService {

    private final PersonRepository personRepository;

    @Autowired
    public PersonServiceImpl(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<PersonDto> getAllPersons() {
        return personRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public PersonDto getPersonById(Integer id) {
        return personRepository.findById(id)
                .map(this::convertToDto)
                .orElseThrow(() -> new PersonNotFoundException("Person not found with id: " + id));
    }

    public PersonDto createPerson(PersonDto personDto) {
        Person person = convertToEntity(personDto);
        Person savedPerson = personRepository.save(person);
        return convertToDto(savedPerson);
    }

    public PersonDto updatePerson(Integer id, PersonDto personDto) {
        Person personDetails = convertToEntity(personDto);
        Person person = personRepository.findById(id)
                .orElseThrow(() -> new PersonNotFoundException("Person not found with id: " + id));

        person.setRut(personDetails.getRut());
        person.setFirstname(personDetails.getFirstname());
        person.setLastname(personDetails.getLastname());
        person.setBirthDate(personDetails.getBirthDate());
        person.setAddress(personDetails.getAddress());

        Person updatedPerson = personRepository.save(person);
        return convertToDto(updatedPerson);
    }

    public void deletePerson(Integer id) {
        if (!personRepository.existsById(id)) {
            throw new PersonNotFoundException("Person not found with id: " + id);
        }
        personRepository.deleteById(id);
    }

    private Person convertToEntity(PersonDto dto) {
        return Person.builder()
                .rut(dto.getRut())
                .firstname(dto.getFirstname())
                .lastname(dto.getLastname())
                .birthDate(dto.getBirthDate())
                .address(dto.getAddress())
                .build();
    }

    private PersonDto convertToDto(Person person) {
        return PersonDto.builder()
                .id(person.getId())
                .rut(person.getRut())
                .firstname(person.getFirstname())
                .lastname(person.getLastname())
                .birthDate(person.getBirthDate())
                .address(person.getAddress())
                .build();
    }

}
