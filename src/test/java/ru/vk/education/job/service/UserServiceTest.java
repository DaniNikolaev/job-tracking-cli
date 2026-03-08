package ru.vk.education.job.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import ru.vk.education.job.model.User;
import java.util.Set;
import java.util.List;

@DisplayName("Тесты для UserService")
class UserServiceTest {

    private UserService userService;
    private User alice;
    private User bob;

    @BeforeEach
    void setUp() {
        userService = new UserService();
        alice = new User("Alice", Set.of("java", "python"), 5);
        bob = new User("Bob", Set.of("c++", "linux"), 3);
    }

    @Test
    @DisplayName("Добавление пользователя")
    void testAddUser() {
        userService.addUser(alice);

        assertTrue(userService.userExists("alice"));
        List<User> aliceUsers =  userService.getUsersByName(alice.getName());
        User lastAliceUser = aliceUsers.get(aliceUsers.size() - 1);
        assertEquals(alice, lastAliceUser);
        assertEquals(1, userService.getAllUsers().size());
    }

    @Test
    @DisplayName("Добавление пользователей с одинаковыми именами")
    void testAddUsersWithSameName() {
        User alice1 = new User("Alice", Set.of("java"), 5);
        User alice2 = new User("Alice", Set.of("python"), 3);

        userService.addUser(alice1);
        userService.addUser(alice2);

        List<User> alices = userService.getUsersByName("alice");
        assertEquals(2, alices.size());
        assertEquals(2, userService.getAllUsers().size());
    }

    @Test
    @DisplayName("Поиск пользователя по имени")
    void testGetUsersByName() {
        userService.addUser(alice);
        userService.addUser(bob);

        List<User> found = userService.getUsersByName("alice");
        assertEquals(1, found.size());
        assertEquals("alice", found.get(0).getName());

        List<User> notFound = userService.getUsersByName("charlie");
        assertTrue(notFound.isEmpty());
    }

    @Test
    @DisplayName("Получение всех пользователей")
    void testGetAllUsers() {
        userService.addUser(alice);
        userService.addUser(bob);

        List<User> allUsers = userService.getAllUsers();
        assertEquals(2, allUsers.size());
        assertTrue(allUsers.contains(alice));
        assertTrue(allUsers.contains(bob));
    }
}