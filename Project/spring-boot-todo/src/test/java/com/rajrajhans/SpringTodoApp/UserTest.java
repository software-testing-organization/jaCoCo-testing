package com.rajrajhans.SpringTodoApp;

import com.rajrajhans.SpringTodoApp.services.*;
import com.rajrajhans.SpringTodoApp.repositories.*;
import com.rajrajhans.SpringTodoApp.models.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith (MockitoExtension.class)
public class UserTest {
    // creating the mock data for the repository 
    @Mock 
    private UserRepository userRepo;

    @InjectMocks 
    private UserService userService;

    // defining two existing users 
    private User user1;
    private User user2;

    @BeforeEach
    void existingUsers(){
         user1 = new User("johndoe", "password123", "USER");
         user2 = new User("janedoe", "password456", "USER");

         user1.setId(1L);
         user2.setId(2L);
    }

    @Test 
    void AddingUser() {
        User user = new User("johndoe", "password123", "USER");
        user.setId(3L);
        when(userRepo.save(user)).thenReturn(user);

        Long userID = userService.addUser(user);
        // confirming the created user ID is actually the created userID of the user 
        assertEquals(3L, userID);
    }

    @Test 
    void updatingUser() {
        // updating the target users ID 
        when(userRepo.save(user1)).thenReturn(user1);
        userService.updateUser(1L, user1);

        assertEquals(1L, user1.getId());
    }
    
    @Test 
    void getUser(){
        // getting a user based on their id 
        when(userRepo.findById(1L)).thenReturn(java.util.Optional.ofNullable(user1));
        User user = userService.getUser(1L);
        assertEquals("johndoe", user.getUsername());
    }

    @Test 
    void getUsers() {
        // testing if the getUsers service outputs the correct number of users in the repository
        when(userRepo.findAll()).thenReturn(java.util.Arrays.asList(user1, user2));
        java.util.List<User> users = userService.getUsers();

        assertEquals(2, users.size());
    }
    
    @Test 
    void deleteUser() {
        // telling void methods to do nothing when called 
        doNothing().when(userRepo).delete(any(User.class));

        when(userRepo.findById(1L)).thenReturn(java.util.Optional.ofNullable(user1));

        // calling the delete method of the service to trigger the delete 
        // method of the repository
        userService.deleteUser(1L);

        // verifying the delete method was called for the correct user
        verify(userRepo).delete(user1);
        verify(userRepo).findById(1L);
    }
}
