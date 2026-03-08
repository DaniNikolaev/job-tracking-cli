package ru.vk.education.job.cli;

import ru.vk.education.job.model.Job;
import ru.vk.education.job.model.User;
import ru.vk.education.job.service.JobService;
import ru.vk.education.job.service.RecommenderService;
import ru.vk.education.job.service.UserService;

import java.util.*;
import java.util.stream.Collectors;

public class CommandProcessor {
    private final UserService userService;
    private final JobService jobService;
    private final RecommenderService recommenderService;

    public CommandProcessor(){
        this.userService = new UserService();
        this.jobService = new JobService();
        this.recommenderService = new RecommenderService(jobService);
    }

    public void processCommand(String commandLine){
        if (commandLine == null || commandLine.trim().isEmpty()){
            return;
        }
        String[] parts = commandLine.trim().split("\\s+");
        String command = parts[0].toLowerCase();

        switch (command){
            case "user":
                handleUserCommand(parts);
                break;
            case "user-list":
                handleUserListCommand();
                break;
            case "job":
                handleJobCommand(parts);
                break;
            case "job-list":
                handleJobListCommand();
                break;
            case "suggest":
                handleSuggestCommand(parts);
                break;
            case "exit":
                System.exit(0);
                break;
            default:
        }
    }

    private void handleUserCommand(String[] parts){
        if (parts.length < 2) return;

        String name = parts[1];
        Set<String> skills = new HashSet<>();
        int experience = 0;

        for (int i=2; i<parts.length; i++){
            String param = parts[i];
            if (param.startsWith("--skills=")){
                String skillStr = param.substring("--skills=".length());
                skills = Arrays.stream(skillStr.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toSet());
            } else if (param.startsWith("--exp=")){
                try {
                    experience = Integer.parseInt(param.substring("--exp=".length()));
                } catch (NumberFormatException ignored){

                }
            }

        }
        User user = new User(name, skills, experience);
        userService.addUser(user);
    }

    private void handleUserListCommand(){
        List<User> users = userService.getAllUsers().stream()
                .sorted(Comparator.comparing(User::getName))
                .toList();
        for (User user: users){
            System.out.println(user);
        }
    }

    private void handleJobCommand(String[] parts){
        if (parts.length < 2) return;

        String title = parts[1];
        String company = "";
        Set<String> tags = new HashSet<>();
        int requiredExperience = 0;

        for (int i=2; i<parts.length; i++){
            String param = parts[i];
            if (param.startsWith("--company=")){
                company = param.substring("--company=".length());
            } else if (param.startsWith("--tags=")){
                String tagStr = param.substring("--tags=".length());
                tags = Arrays.stream(tagStr.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .collect(Collectors.toSet());
            } else if (param.startsWith("--exp=")){
                try {
                    requiredExperience = Integer.parseInt(param.substring("--exp=".length()));
                } catch (NumberFormatException ignored){

                }
            }

        }
        Job job = new Job(title, company, tags, requiredExperience);
        jobService.addJob(job);
    }

    private void handleJobListCommand(){
        List<Job> jobs = jobService.getAllJobs();
        for (Job job: jobs){
            System.out.println(job.toShortString());
        }
    }

    private void handleSuggestCommand(String[] parts){
        if (parts.length < 2) return;

<<<<<<< HEAD
        String username = parts[1].toLowerCase();
        List<User> users = userService.getUsersByName(username);
        if (users.isEmpty()) return;
        User user = users.get(users.size() - 1);
=======
        String username = parts[1];
        User user = userService.getUser(username);

        if (user == null) return;
>>>>>>> bc0f7a6a2eaf53b55487170079db56a92bdab92c

        List<Job> suggestions = recommenderService.suggestJobs(user, 2);
        for (Job job: suggestions){
            System.out.println(job.toShortString());
        }
    }
}
