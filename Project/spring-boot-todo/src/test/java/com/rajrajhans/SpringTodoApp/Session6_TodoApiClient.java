package com.rajrajhans.SpringTodoApp;

import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import java.util.Map;

// The only place that knows the todo URLs (our "page object" for an API)
class TodoApiClient {

    private final TestRestTemplate rest;
    private final String token;

    TodoApiClient(TestRestTemplate rest, String token) {
        this.rest = rest;
        this.token = token;
    }

    ResponseEntity<Void> create(String task, long userId) {
        return rest.exchange("/todos", HttpMethod.POST, request(body(task, userId)), Void.class);
    }

    Map[] listByUser(long userId) {
        return rest.exchange("/todos/user/" + userId, HttpMethod.GET, request(null), Map[].class).getBody();
    }

    ResponseEntity<Void> update(long todoId, String task, long userId) {
        return rest.exchange("/todos/" + todoId, HttpMethod.PUT, request(body(task, userId)), Void.class);
    }

    ResponseEntity<Void> delete(long todoId) {
        return rest.exchange("/todos/" + todoId, HttpMethod.DELETE, request(null), Void.class);
    }

    private Map<String, Object> body(String task, long userId) {
        return Map.of("task", task, "author", Map.of("id", userId));
    }

    private HttpEntity<Object> request(Object body) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        return new HttpEntity<>(body, headers);
    }
}
