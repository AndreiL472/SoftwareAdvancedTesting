package org.example.user;

import java.util.List;

public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserById(int userId){
        return userRepository.getUserById(userId).orElseThrow();
    }

    public List<User> getAllUsers(){
        return userRepository.getAllUsers();
    }

    public User addUser(User user, UserValidator validator){
        if(validator.isUserValid(user)){
            return userRepository.addUser(user);
        }
        throw new IllegalArgumentException("User is not valid");
    }

    public User createUser(String name, int id) {
        User user = new User(id, name);
        return userRepository.addUser(user);
    }
}
