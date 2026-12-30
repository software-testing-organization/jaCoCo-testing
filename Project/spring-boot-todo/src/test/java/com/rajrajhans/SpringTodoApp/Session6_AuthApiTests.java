package com.rajrajhans.SpringTodoApp;

import com.rajrajhans.SpringTodoApp.models.AuthProvider;
import com.rajrajhans.SpringTodoApp.models.AuthRequest;
import com.rajrajhans.SpringTodoApp.models.User;
import com.rajrajhans.SpringTodoApp.repositories.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)//to avoid clashes with 8080
public class Session6_AuthApiTests {

    @Autowired
    private TestRestTemplate testRestTemplate;

    @Autowired
    private UserRepository userRepository;

    private User user;

    @BeforeEach
    void createUser(){

        String userName = "test_user" + System.currentTimeMillis();

        user = new User(userName,
                "test456",
                "ROLE_USER");

        user.setProvider(AuthProvider.local);

        userRepository.save(user);
    }

    @AfterEach
    void deleteUser(){
        userRepository.delete(user);
    }

    // TC-03: a request with no token is rejected
    @Test
    void todosWithoutTokenIsUnauthorized() {
        ResponseEntity<String> response =
                testRestTemplate.getForEntity("/todos", String.class);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    // TC-01: a valid login returns a token
    @Test
    void validLoginReturnsToken() {
        AuthRequest request = new AuthRequest(user.getUsername(), "test456");

        ResponseEntity<Map> response =
                testRestTemplate.postForEntity("/authenticate", request, Map.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().get("jwtToken"));
    }

    // TC-04: a normal user cannot open the admin page
    @Test
    void normalUserCannotAccessAdmin() {
        // log in first to get a token
        AuthRequest request = new AuthRequest(user.getUsername(), "test456");
        String token = (String) testRestTemplate
                .postForEntity("/authenticate", request, Map.class)
                .getBody().get("jwtToken");

        // call /admin with that token
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        ResponseEntity<String> response = testRestTemplate.exchange(
                "/admin", HttpMethod.GET, new HttpEntity<>(headers), String.class);

        assertEquals(HttpStatus.FORBIDDEN, response.getStatusCode());
    }



}
