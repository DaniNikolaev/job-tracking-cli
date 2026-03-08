package ru.vk.education.job.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@DisplayName("Тесты для класса Job")
class JobTest {

    @Test
    @DisplayName("Создание вакансии с тегами")
    void testJobCreation() {
        Set<String> tags = Set.of("Java", "Spring", "Backend");
        Job job = new Job("Java_Backend", "VK", tags, 5);

        assertEquals("Java_Backend", job.getTitle());
        assertEquals("VK", job.getCompany());
        assertEquals(Set.of("java", "spring", "backend"), job.getTags());
        assertEquals(5, job.getRequiredExperience());
    }

    @Test
    @DisplayName("Проверка toShortString формата")
    void testToShortString() {
        Set<String> tags = Set.of("Java", "Spring", "Backend");
        Job job = new Job("Java_Backend", "VK", tags, 5);

        String expected = "Java_Backend at VK";
        assertEquals(expected, job.toShortString());
    }
}