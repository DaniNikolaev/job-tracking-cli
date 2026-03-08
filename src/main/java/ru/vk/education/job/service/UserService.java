package ru.vk.education.job.service;

import ru.vk.education.job.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UserService {
    private final List<User> users = new ArrayList<>();

    public void addUser(User user){
        users.add(user);
    }

    public List<User> getUsersByName(String name){
        return users.stream()
                .filter(user -> user.getName().equals(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public boolean userExists(String name){
        return !getUsersByName(name).isEmpty();
    }


    public List<User> getAllUsers(){
        return new ArrayList<>(users);
    }
}
