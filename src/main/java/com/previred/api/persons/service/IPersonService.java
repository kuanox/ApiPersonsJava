package com.previred.api.persons.service;

import com.previred.api.persons.dto.PersonDto;
import com.previred.api.persons.model.Person;

import java.util.List;

public interface IPersonService {
    List<PersonDto> getAllPersons();
    PersonDto getPersonById(Integer id);
    PersonDto createPerson(PersonDto personDto);
    PersonDto updatePerson(Integer id, PersonDto personDto);
    void deletePerson(Integer id);
}
