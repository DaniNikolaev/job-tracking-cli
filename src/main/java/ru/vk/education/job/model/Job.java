package ru.vk.education.job.model;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class Job {
    private final String title;
    private final String company;
    private final Set<String> tags;
    private final int requiredExperience;

    public Job(String title, String company, Set<String> tags,int requiredExperience){
        this.title = title;
        this.company = company;
        this.tags = tags.stream()
                .map(String::toLowerCase)
                .collect(Collectors.toSet());
        this.requiredExperience = requiredExperience;
    }

    public String getTitle(){
        return title;
    }

    public String getCompany(){
        return company;
    }

    public Set<String> getTags(){
        return new HashSet<String>(tags);
    }

    public int getRequiredExperience(){
        return requiredExperience;
    }

    public String toShortString(){
        return title + " at " + company;
    }
}
