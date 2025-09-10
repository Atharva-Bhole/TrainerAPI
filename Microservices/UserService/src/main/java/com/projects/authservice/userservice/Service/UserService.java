package com.projects.authservice.userservice.Service;

import com.projects.authservice.userservice.Model.User;
import com.projects.authservice.userservice.Repository.UserRepository;
import com.projects.authservice.userservice.Utils.Roles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user) {
        return this.userRepository.save(user);
    }

    public Optional<User> findUserByEmail(String email) {
        return this.userRepository.findByEmail(email);
    }

    public List<User> findAllUsers() {
        return this.userRepository.findAll();
    }

    public List<User> findAllTrainers(){
        return this.userRepository.findUserByRole(Roles.TRAINER);
    }
    
    public List<User> findAllStudents(){
        return this.userRepository.findUserByRole(Roles.STUDENT);
    }

    public User updateUser(User user) {
        return this.userRepository.save(user);
    }

    public void deleteUser(User user) {
        this.userRepository.delete(user);
    }

    public void saveAll(List<User> users) {
        userRepository.saveAll(users);
    }
}
