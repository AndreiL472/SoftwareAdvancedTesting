package org.example.user;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository repository; // one option to mock objects

    private static final int ID = 7;

    private static final User USER = new User(ID, "Lucian");

    private static final List<User> USER_LIST = List.of(USER,new User(3, "Ionut"),
            new User(8,"Bogdan"));

    @InjectMocks
    private UserService userService;

    @Test
    void getUserById() {
        when(repository.getUserById(Mockito.anyInt())).thenReturn(Optional.of(USER));

        assertEquals(USER, userService.getUserById(ID));

        verify(repository).getUserById(ID);
    }

    @Test
    void testAddUserValid(){
        UserValidator validator = Mockito.mock(UserValidator.class); // another option to mock objects
        when(validator.isUserValid(USER)).thenReturn(true);
        when(repository.addUser(USER)).thenReturn(USER);

        assertEquals(7, userService.addUser(USER, validator).getId());
        verify(validator).isUserValid(USER);
        verify(repository).addUser(USER);
    }

    @Test
    void testAddUserNotValid(){
        UserValidator validator = Mockito.mock(UserValidator.class); // another option to mock objects
        when(validator.isUserValid(USER)).thenReturn(false);

        assertThrows(IllegalArgumentException.class, () -> userService.addUser(USER, validator));
        Mockito.verifyNoInteractions(repository);
    }

    @Test
    void testAddUserException(){
        UserValidator userValidator = Mockito.mock(UserValidator.class);
        when(userValidator.isUserValid(USER)).thenReturn(true);
        when(repository.addUser(USER)).thenThrow(NullPointerException.class);

        assertThrows(NullPointerException.class, () -> userService.addUser(USER, userValidator));

        verify(userValidator).isUserValid(USER);
        verify(repository).addUser(USER);

    }

    @Test
    void testCreateUser(){
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        userService.createUser("Andrei", 10);

        verify(repository).addUser(captor.capture());
        User user= captor.getValue();
        assertEquals("Andrei", user.getName());
        assertEquals(10, user.getId());
    }

    @Test
    void testGetAllUsers(){
        when(repository.getAllUsers()).thenReturn(USER_LIST);
        assertEquals(USER_LIST, userService.getAllUsers());
        assertEquals(ID, userService.getAllUsers().get(0).getId());
    }
}