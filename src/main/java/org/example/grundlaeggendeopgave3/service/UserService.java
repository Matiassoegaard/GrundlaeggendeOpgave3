package org.example.grundlaeggendeopgave3.service;


import org.example.grundlaeggendeopgave3.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private List<User> users = new ArrayList<>();

    public void createUser(String name, String email) {
        users.add(new User(name, email));
    }



    public void updateUser(String oldName, String oldEmail, String newName, String newEmail) {
        for (User user : users) {
            if (user.getName().equals(oldName) && user.getEmail().equals(oldEmail)) {
                user.setName(newName);
                user.setEmail(newEmail);
                break;
            }
        }
    }



    public List<User> getUsers() {
        return users;
    }





}
