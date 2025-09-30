package com.previred.api.persons.controller;

import com.previred.api.persons.dto.PersonDto;
import com.previred.api.persons.model.Person;
import com.previred.api.persons.service.impl.PersonServiceImpl;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.core.util.Json;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PersonControllerTest {
    @Mock
    private PersonServiceImpl personService;

    @InjectMocks
    private PersonController personController;
    
    private PersonDto personDto;
    
    @BeforeEach
    void setUp() {

        ObjectNode address = Json.mapper().createObjectNode()
                .put("street", "Ojos del Salado #603")
                .put("comuna", "Talagante")
                .put("region", "Metropolitana");

        personDto = PersonDto.builder()
                .id(1)
                .rut("120347675")
                .firstname("John")
                .lastname("Doe")
                .birthDate("10-10-1979")
                .address(address)
                .build();
    }

    @Test
    void getAllPersons_ShouldReturnListOfUsers() {
        when(personService.getAllPersons()).thenReturn(List.of(personDto));

        ResponseEntity<List<PersonDto>> response = personController.getAllPersons();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isEmpty());
        assertEquals(1, response.getBody().size());
        verify(personService, times(1)).getAllPersons();
    }

    @Test
    void getPersonById_ShouldReturnUser_WhenUserExists() {
        when(personService.getPersonById(1)).thenReturn(personDto);

        ResponseEntity<PersonDto> response = personController.getPersonById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(personDto.getFirstname(), response.getBody().getFirstname());
        verify(personService, times(1)).getPersonById(1);
    }

    @Test
    void updatePerson_ShouldReturnUpdatedUser_WhenUserExists() {
        when(personService.updatePerson(1, personDto)).thenReturn(personDto);

        ResponseEntity<PersonDto> response = personController.updatePerson(1, personDto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(personDto.getFirstname(), response.getBody().getFirstname());
        verify(personService, times(1)).updatePerson(1, personDto);
    }

    @Test
    void deletePerson_ShouldReturnNoContent_WhenUserExists() {
        doNothing().when(personService).deletePerson(1);

        ResponseEntity<Void> response = personController.deletePerson(1);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(personService, times(1)).deletePerson(1);
    }
}