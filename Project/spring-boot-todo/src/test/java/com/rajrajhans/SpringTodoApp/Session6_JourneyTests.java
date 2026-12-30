package com.rajrajhans.SpringTodoApp;

import com.rajrajhans.SpringTodoApp.models.*;
import com.rajrajhans.SpringTodoApp.repositories.*;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class Session6_JourneyTests {

    @Autowired private TestRestTemplate rest;
    @Autowired private UserRepository userRepository;
    @Autowired private TodoRepository todoRepository;

    private User user;
    private TodoApiClient todos;

    @BeforeEach
    void createUserAndLogin() {
        user = new User("journey_" + System.currentTimeMillis(), "test456", "ROLE_USER");
        user.setProvider(AuthProvider.local);
        userRepository.save(user);

        String token = (String) rest.postForEntity("/authenticate",
                        new AuthRequest(user.getUsername(), "test456"), Map.class)
                .getBody().get("jwtToken");
        todos = new TodoApiClient(rest, token);
    }

    @AfterEach
    void cleanUp() {
        // todos first, because they point to the user
        todoRepository.deleteAll(todoRepository.findByAuthorId(user.getId()));
        userRepository.delete(user);
    }

    // TC-05
    @Test
    void createAndListTodo() {
        todos.create("Write report", user.getId());

        Map[] list = todos.listByUser(user.getId());

        assertEquals(1, list.length);
        assertEquals("Write report", list[0].get("task"));
    }

    // TC-06
    @Test
    void updateAndDeleteTodo() {
        todos.create("Old task", user.getId());
        long id = ((Number) todos.listByUser(user.getId())[0].get("id")).longValue();

        todos.update(id, "New task", user.getId());
        Map[] updated = todos.listByUser(user.getId());
        assertEquals(1, updated.length);
        assertEquals("New task", updated[0].get("task"));

        todos.delete(id);
        assertEquals(0, todos.listByUser(user.getId()).length);
    }
}
