package ru.vk.education.job;

import ru.vk.education.job.cli.CommandProcessor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CommandProcessor commandProcessor = new CommandProcessor();
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()){
            String command = scanner.nextLine();
            commandProcessor.processCommand(command);
        }

    }
}