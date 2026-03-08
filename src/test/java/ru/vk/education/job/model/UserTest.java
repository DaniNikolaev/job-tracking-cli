package ru.vk.education.job.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@DisplayName("Тесты для класса User")
class UserTest {

    @Test
    @DisplayName("Создание пользователя с навыками")
    void testUserCreation() {
        Set<String> skills = Set.of("Java", "Python", "SQL");
        User user = new User("Alice", skills, 5);

        assertEquals("alice", user.getName());
        assertEquals(Set.of("java", "python", "sql"), user.getSkills());
        assertEquals(5, user.getExperience());
    }

    @Test
    @DisplayName("Создание пользователя с дубликатами навыков")
    void testUserWithDuplicateSkills() {
        List<String> skillsList = Arrays.asList("Java", "Java", "JAVA");
        Set<String> skills = new HashSet<>(skillsList);  //
        User user = new User("Bob", skills, 3);

        assertEquals(1, user.getSkills().size());
        assertTrue(user.getSkills().contains("java"));
    }

    @Test
    @DisplayName("Проверка toString формата")
    void testToString() {
        Set<String> skills = Set.of("java", "python", "sql");
        User user = new User("Alice", skills, 5);

        String expected = "alice java,python,sql 5";
        assertEquals(expected, user.toString());
    }
}