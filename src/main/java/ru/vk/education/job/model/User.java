package ru.vk.education.job.model;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class User {
    private final String name;
    private final Set<String> skills;
    private final int experience;

    public User(String name, Set<String> skills, int experience){
        this.name=name.toLowerCase();
        this.skills=skills.stream()
                .map(String::toLowerCase)
                .collect(Collectors.toSet());
        this.experience=experience;
    }

    public String getName(){
        return name;
    }

    public Set<String> getSkills(){
        return new HashSet<>(skills);
    }

    public int getExperience(){
        return experience;
    }

    @Override
    public String toString(){
        String skillsStr = skills.stream()
                .sorted()
                .collect(Collectors.joining(","));
        return name + " " + skillsStr + " " + experience;
    }
}
