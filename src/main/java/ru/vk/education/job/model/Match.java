package ru.vk.education.job.model;


public class Match {
    private final User user;
    private final Job job;
    private final double score;

    public Match(User user, Job job, double score){
        this.user = user;
        this.job = job;
        this.score = score;
    }

    public User getUser(){
        return user;
    }

    public Job getJob(){
        return job;
    }

    public double getScore(){
        return score;
    }

}
