package ru.vk.education.job.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import ru.vk.education.job.model.Job;
import ru.vk.education.job.model.User;
import java.util.Set;
import java.util.List;

@DisplayName("Тесты для RecommenderService")
class RecommenderServiceTest {

    private JobService jobService;
    private RecommenderService recommenderService;
    private User javaDev;

    @BeforeEach
    void setUp() {
        jobService = new JobService();
        recommenderService = new RecommenderService(jobService);

        javaDev = new User("Alice", Set.of("java", "spring", "sql"), 3);

        jobService.addJob(new Job("Backend Dev", "VK",
                Set.of("java", "spring", "sql"), 2));
        jobService.addJob(new Job("Python Dev", "Yandex",
                Set.of("python", "django", "postgresql"), 3));
        jobService.addJob(new Job("Fullstack", "Tinkoff",
                Set.of("java", "react", "sql"), 4));
    }

    @Test
    @DisplayName("Поиск подходящих вакансий для Java разработчика")
    void testSuggestForJavaDev() {
        List<Job> suggestions = recommenderService.suggestJobs(javaDev, 2);

        assertEquals(2, suggestions.size());

        assertEquals("Backend Dev", suggestions.get(0).getTitle());
        assertEquals("VK", suggestions.get(0).getCompany());
    }

    @Test
    @DisplayName("Поиск подходящих вакансий с недостаточным опытом")
    void testSuggestWithInsufficientExperience() {
        User junior = new User("Charlie", Set.of("java", "sql"), 1);

        jobService.addJob(new Job("Senior Dev", "Google",
                Set.of("java", "sql"), 5));

        List<Job> suggestions = recommenderService.suggestJobs(junior, 5);

        assertFalse(suggestions.isEmpty());
    }

    @Test
    @DisplayName("Поиск для null пользователя")
    void testSuggestForNullUser() {
        List<Job> suggestions = recommenderService.suggestJobs(null, 2);
        assertTrue(suggestions.isEmpty());
    }

    @Test
    @DisplayName("Проверка расчета score")
    void testScoreCalculation() {
        jobService = new JobService();
        recommenderService = new RecommenderService(jobService);

        User user = new User("Test", Set.of("java", "sql"), 2);
        Job job = new Job("Test Job", "Test Co", Set.of("java", "sql", "python"), 1);

        jobService.addJob(job);
        List<Job> suggestions = recommenderService.suggestJobs(user, 1);

        assertEquals(1, suggestions.size());
        assertEquals("Test Job", suggestions.get(0).getTitle());
    }
}