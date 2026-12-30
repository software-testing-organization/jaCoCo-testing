package com.rajrajhans.SpringTodoApp;

import com.rajrajhans.SpringTodoApp.models.AuthUserDetails;
import com.rajrajhans.SpringTodoApp.models.User;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RoleParsingTest {

    @ParameterizedTest
    @CsvSource({
            "'ROLE_USER', 1",
            "'ROLE_ADMIN', 1",
            "'ROLE_USER,ROLE_ADMIN', 2",
            "'ROLE_USER,ROLE_ADMIN,ROLE_TESTER', 3"
    }) //technically like a list that inserts the values into the roles parameter one at a time as it checks the authuserdetails against the expected int size
    void splitsRolesIntoAuthorities(String roles, int expected) {
        User user = new User("Jake Elchon", "jake123", roles); //random user is assigned a role

        AuthUserDetails details = new AuthUserDetails(user);

        assertEquals(expected, details.getAuthorities().size());// compares the integer size to the size of the roles list, a single role has a size of 1 corresponding to its integer pair
                                                                    // or you could say compares integer pair to number of authorities/roles
    }
}
