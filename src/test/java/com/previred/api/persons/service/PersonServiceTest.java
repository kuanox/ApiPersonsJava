package com.previred.api.persons.service;

import com.previred.api.persons.dto.PersonDto;
import com.previred.api.persons.exeption.PersonNotFoundException;
import com.previred.api.persons.model.Person;
import com.previred.api.persons.repository.PersonRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.previred.api.persons.service.impl.PersonServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PersonServiceTest {
    @Mock
    private PersonRepository personRepository;

    @InjectMocks
    private PersonServiceImpl personService;

    private Person person;
    private JsonNode address;

    @BeforeEach
    void setUp() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        address = mapper.readTree("{\"street\":\"Main St\",\"city\":\"Santiago\"}");

        person = Person.builder()
                .id(1)
                .rut("12345678-9")
                .firstname("John")
                .lastname("Doe")
                .birthDate("1990-01-01")
                .address(address)
                .build();
    }

    @Test
    void getAllPersons_ShouldReturnListOfPersonDto() {
        when(personRepository.findAll()).thenReturn(List.of(person));

        List<PersonDto> result = personService.getAllPersons();

        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        assertEquals(person.getRut(), result.get(0).getRut());
        verify(personRepository, times(1)).findAll();
    }

    @Test
    void getPersonById_ShouldReturnPersonDto_WhenPersonExists() {
        when(personRepository.findById(person.getId())).thenReturn(Optional.of(person));

        PersonDto result = personService.getPersonById(person.getId());

        assertNotNull(result);
        assertEquals(person.getRut(), result.getRut());
        verify(personRepository, times(1)).findById(person.getId());
    }

    @Test
    void getPersonById_ShouldThrowException_WhenPersonNotExists() {
        when(personRepository.findById(person.getId())).thenReturn(Optional.empty());

        assertThrows(PersonNotFoundException.class, () -> personService.getPersonById(person.getId()));
        verify(personRepository, times(1)).findById(person.getId());
    }

    @Test
    void updatePerson_ShouldReturnUpdatedPersonDto_WhenPersonExists() throws Exception {
        PersonDto updatedPerson = PersonDto.builder()
                .rut("98765432-1")
                .firstname("Updated")
                .lastname("Name")
                .birthDate("1985-05-05")
                .address(address)
                .build();

        Person savedPerson = Person.builder()
                .id(person.getId())
                .rut(updatedPerson.getRut())
                .firstname(updatedPerson.getFirstname())
                .lastname(updatedPerson.getLastname())
                .birthDate(updatedPerson.getBirthDate())
                .address(updatedPerson.getAddress())
                .build();

        when(personRepository.findById(person.getId())).thenReturn(Optional.of(person));
        when(personRepository.save(any(Person.class))).thenReturn(savedPerson);

        PersonDto result = personService.updatePerson(person.getId(), updatedPerson);

        assertNotNull(result);
        assertEquals(updatedPerson.getRut(), result.getRut());
        assertEquals(updatedPerson.getFirstname(), result.getFirstname());
        verify(personRepository, times(1)).findById(person.getId());
        verify(personRepository, times(1)).save(any(Person.class));
    }

    @Test
    void updatePerson_ShouldThrowException_WhenPersonNotExists() {
        when(personRepository.findById(person.getId())).thenReturn(Optional.empty());

        PersonDto personDto = PersonDto.builder()
                .rut(person.getRut())
                .firstname(person.getFirstname())
                .lastname(person.getLastname())
                .birthDate(person.getBirthDate())
                .address(person.getAddress())
                .build();

        assertThrows(PersonNotFoundException.class, () -> personService.updatePerson(person.getId(), personDto));
        verify(personRepository, times(1)).findById(person.getId());
        verify(personRepository, never()).save(any());
    }

    @Test
    void deletePerson_ShouldDeletePerson_WhenPersonExists() {
        when(personRepository.existsById(person.getId())).thenReturn(true);

        personService.deletePerson(person.getId());

        verify(personRepository, times(1)).existsById(person.getId());
        verify(personRepository, times(1)).deleteById(person.getId());
    }

    @Test
    void deletePerson_ShouldThrowException_WhenPersonNotExists() {
        when(personRepository.existsById(person.getId())).thenReturn(false);

        assertThrows(PersonNotFoundException.class, () -> personService.deletePerson(person.getId()));
        verify(personRepository, times(1)).existsById(person.getId());
        verify(personRepository, never()).deleteById(any());
    }
}