package ru.vk.education.job.cli;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

@DisplayName("Тесты для CommandProcessor")
class CommandProcessorTest {

    private CommandProcessor processor;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        processor = new CommandProcessor();

        // Перенаправляем System.out для проверки вывода
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @Test
    @DisplayName("Тест команды user-list")
    void testUserListCommand() {
        processor.processCommand("user alice --skills=java,ml,linux --exp=2");
        processor.processCommand("user bob --exp=10 --skills=java,java,java");
        processor.processCommand("user-list");

        String output = outputStream.toString().trim();
        String[] lines = output.split("\n");

        assertEquals(2, lines.length);
        assertTrue(lines[0].startsWith("alice"));
        assertTrue(lines[1].startsWith("bob"));
    }

    @Test
    @DisplayName("Тест команды job-list")
    void testJobListCommand() {
        processor.processCommand("job Backend_Dev --company=VK --tags=java,backend,linux --exp=1");
        processor.processCommand("job Python_Dev --company=Yandex --tags=python,django --exp=2");
        processor.processCommand("job-list");

        String output = outputStream.toString().trim();
        String[] lines = output.split("\n");

        assertEquals(2, lines.length);
        assertTrue(lines[0].contains(" at "));
    }

    @Test
    @DisplayName("Тест команды suggest")
    void testSuggestCommand() {
        processor.processCommand("user alice --skills=java,ml,linux --exp=2");
        processor.processCommand("job Backend_Dev --company=VK --tags=java,backend,linux --exp=1");
        processor.processCommand("job Data_Scientist --company=Yandex --tags=python,ml --exp=3");
        processor.processCommand("suggest alice");

        String output = outputStream.toString().trim();
        String[] lines = output.split("\n");

        // Должна быть как минимум 1 рекомендация (Backend_Dev)
        assertTrue(lines.length > 0);
        assertTrue(lines[0].contains("Backend_Dev at VK"));
    }

    @Test
    @DisplayName("Тест обработки дубликатов")
    void testDuplicateHandling() {
        processor.processCommand("user alice --skills=java --exp=2");
        processor.processCommand("user alice --skills=python --exp=3"); // Тот же пользователь
        processor.processCommand("user-list");

        String output = outputStream.toString().trim();
        String[] lines = output.split("\n");

        // Должны быть оба пользователя (не перезаписался)
        assertEquals(2, lines.length);
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }
}