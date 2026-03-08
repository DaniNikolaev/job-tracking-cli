package ru.vk.education.job.service;

import ru.vk.education.job.model.Job;
import ru.vk.education.job.model.Match;
import ru.vk.education.job.model.User;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RecommenderService {
    private final JobService jobService;

    public RecommenderService(JobService jobService){
        this.jobService = jobService;
    }

    public List<Job> suggestJobs(User user, int maxResults){
        if (user == null){
            return Collections.emptyList();
        }
        List<Match> matches = jobService.getAllJobs().stream()
                .map(job -> new Match(user, job, calculateMatchScore(user, job)))
                .filter(match -> match.getScore() > 0)
                .sorted((m1, m2) -> Double.compare(m2.getScore(), m1.getScore()))
                .limit(maxResults)
                .toList();

        return matches.stream()
                .map(Match::getJob)
                .collect(Collectors.toList());
    }

    private double calculateMatchScore(User user, Job job){
        Set<String> userSkills = user.getSkills();
        Set<String> jobTags = job.getTags();

        long matches = userSkills.stream()
                .filter(jobTags::contains)
                .count();

        if (user.getExperience() < job.getRequiredExperience()){
            return matches / 2.0;
        }

        return matches;
    }
}
