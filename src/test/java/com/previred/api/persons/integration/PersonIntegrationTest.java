package com.previred.api.persons.integration;

import com.previred.api.persons.dto.AuthResponse;
import com.previred.api.persons.dto.LoginRequest;
import com.previred.api.persons.dto.RegisterRequest;
import com.previred.api.persons.dto.PersonDto;
import com.previred.api.persons.repository.PersonRepository;
import com.previred.api.persons.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class PersonIntegrationTest {
    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private UserRepository userRepository;
    
    private RegisterRequest registerRequest;
    private LoginRequest loginRequest;
    
    @BeforeEach
    void setUp() {
        personRepository.deleteAll();
        userRepository.deleteAll();

        registerRequest = RegisterRequest.builder()
                .firstname("John")
                .lastname("Doe")
                .email("john.doe@example.com")
                .password("password")
                .build();

        loginRequest = LoginRequest.builder()
                .email("john.doe@example.com")
                .password("password")
                .build();
    }

    @Test
    void registerAndLogin_ShouldReturnToken() {
        // Register
        ResponseEntity<AuthResponse> registerResponse = restTemplate.postForEntity(
                "/api/v1/auth/register",
                registerRequest,
                AuthResponse.class);
        
        assertEquals(HttpStatus.OK, registerResponse.getStatusCode());
        assertNotNull(registerResponse.getBody().getToken());
        
        // Login
        ResponseEntity<AuthResponse> loginResponse = restTemplate.postForEntity(
                "/api/v1/auth/login",
                loginRequest,
                AuthResponse.class);
        
        assertEquals(HttpStatus.OK, loginResponse.getStatusCode());
        assertNotNull(loginResponse.getBody().getToken());
    }

    @Test
    void getPerson_ShouldReturnPerson_WhenAuthenticated() {
        // Register
        ResponseEntity<AuthResponse> registerResponse = restTemplate.postForEntity(
                "/api/v1/auth/register",
                registerRequest,
                AuthResponse.class);

        assertNotNull(registerResponse.getBody());
        String token = registerResponse.getBody().getToken();
        
        // Get Person with token
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);
        
        ResponseEntity<PersonDto[]> PersonsResponse = restTemplate.exchange(
                "/api/v1/persons",
                HttpMethod.GET,
                requestEntity,
                PersonDto[].class);
        
        assertEquals(HttpStatus.OK, PersonsResponse.getStatusCode());
        assertNotNull(PersonsResponse.getBody());
        assertEquals(0, PersonsResponse.getBody().length);
    }

    @Test
    void getPerson_ShouldReturnOk_WhenNotAuthenticated() {
        ResponseEntity<PersonDto[]> response = restTemplate.getForEntity(
                "/api/v1/persons",
                PersonDto[].class);

        assertEquals(HttpStatus.FORBIDDEN, response.getStatusCode());
    }
}