package ru.vk.education.job.service;

import ru.vk.education.job.model.Job;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JobService {
    private final Map<String, Job> jobs = new HashMap<>();

    public void addJob(Job job){
        jobs.putIfAbsent(job.getTitle().toLowerCase(), job);
    }

    public Job getJob(String title){
        return jobs.get(title.toLowerCase());
    }

    public boolean existJob(String title){
        return jobs.containsKey(title.toLowerCase());
    }

    public List<Job> getAllJobs(){
        return new ArrayList<>(jobs.values());
    }
}
