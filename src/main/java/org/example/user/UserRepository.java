package org.example.user;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    User addUser(User user);

    List<User> getAllUsers();

    Optional<User> getUserById(int userId);
}
