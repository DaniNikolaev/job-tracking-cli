package ru.vk.education.job.service;

import ru.vk.education.job.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UserService {
<<<<<<< HEAD
    private final List<User> users = new ArrayList<>();

    public void addUser(User user){
        users.add(user);
    }

    public List<User> getUsersByName(String name){
        return users.stream()
                .filter(user -> user.getName().equals(name.toLowerCase()))
                .collect(Collectors.toList());
=======
    private final Map<String, User> users = new HashMap<>();

    public void addUser(User user){
        users.putIfAbsent(user.getName(), user);
    }

    public User getUser(String name){
        return users.get(name.toLowerCase());
>>>>>>> bc0f7a6a2eaf53b55487170079db56a92bdab92c
    }

    public boolean userExists(String name){
        return !getUsersByName(name).isEmpty();
    }


    public List<User> getAllUsers(){
<<<<<<< HEAD
        return new ArrayList<>(users);
=======
        return new ArrayList<>(users.values());
>>>>>>> bc0f7a6a2eaf53b55487170079db56a92bdab92c
    }
}
