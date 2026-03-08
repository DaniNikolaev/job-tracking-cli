package ru.vk.education.job.service;

import ru.vk.education.job.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class UserService {
    private final Map<String, User> users = new HashMap<>();

    public void addUser(User user){
        users.putIfAbsent(user.getName(), user);
    }

    public User getUser(String name){
        return users.get(name.toLowerCase());
    }

    public boolean userExists(String name){
        return users.containsKey(name.toLowerCase());
    }

    public List<User> getAllUsers(){
        return new ArrayList<>(users.values());
    }
}
