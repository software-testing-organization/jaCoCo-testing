package com.rajrajhans.SpringTodoApp;

import com.rajrajhans.SpringTodoApp.models.Todo;
import com.rajrajhans.SpringTodoApp.models.User;
import com.rajrajhans.SpringTodoApp.repositories.TodoRepository;
import com.rajrajhans.SpringTodoApp.services.TodoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TodoTest {

    @Mock
    private TodoRepository todoRepo;

    @InjectMocks
    private TodoService todoService;

    private Todo todo1;
    private Todo todo2;
    private User author1;
    private User author2;

    @BeforeEach
    void setUp() {
        author1 = new User("johndoe", "password123", "USER");
        author1.setId(101L);
        author2 = new User("janedoe", "password456", "USER");
        author2.setId(202L);

        todo1 = new Todo("Finish assignment", author1);
        todo1.setId(1001L);
        todo2 = new Todo("Review notes", author2);
        todo2.setId(2002L);
    }

    @Test
    void ReturnAllTodos() {
        when(todoRepo.findAll()).thenReturn(Arrays.asList(todo1, todo2));

        List<Todo> todos = todoService.getTodos();

        assertEquals(2, todos.size());
        assertEquals(1001L, todos.get(0).getId());
        assertEquals(2002L, todos.get(1).getId());
    }

    @Test
    void ReturnTodoForID() {
        when(todoRepo.findById(1001L)).thenReturn(Optional.of(todo1));

        Todo result = todoService.getTodo(1001L);

        assertEquals(1001L, result.getId());

    }

    @Test
    void ReturnNullWhenIdIsNotFound() {
        // return an empty instance when an ID not present in the private attributes is called
        when(todoRepo.findById(9999L)).thenReturn(Optional.empty());

        Todo result = todoService.getTodo(9999L);

        assertNull(result);
    }

    @Test
    void AddTodo() {
        todoService.addTodo(todo1);

        verify(todoRepo).save(todo1);
    }

    @Test
    void TestingUpdateTodo() {
        todoService.updateTodo(3003L, todo1);

        assertEquals(3003L, todo1.getId());
        verify(todoRepo).save(todo1);
    }

    @Test
    void deleteTodo() {
        when(todoRepo.findById(1001L)).thenReturn(Optional.of(todo1));

        todoService.deleteTodo(1001L);

        verify(todoRepo).findById(1001L);
        verify(todoRepo).delete(todo1);
    }

    @Test
    void getTodosByUser() {
        when(todoRepo.findByAuthorId(101L)).thenReturn(Arrays.asList(todo1));

        List<Todo> todos = todoService.getTodosByUser(101L);

        assertEquals(1, todos.size());
        assertEquals(1001L, todos.get(0).getId());
        verify(todoRepo).findByAuthorId(101L);
    }
}
