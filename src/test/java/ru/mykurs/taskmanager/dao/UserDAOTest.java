package ru.mykurs.taskmanager.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.junit.jupiter.api.*;
import ru.mykurs.taskmanager.entity.User;
import ru.mykurs.taskmanager.util.HibernateUtil;
import org.mindrot.jbcrypt.BCrypt;

import static org.junit.jupiter.api.Assertions.*;

class UserDAOTest {

    private UserDAO userDAO;

    @BeforeEach
    void setUp() {
        userDAO = new UserDAO();

        // Очищаем таблицу users перед каждым тестом
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.createNativeQuery("DELETE FROM tasks").executeUpdate();
            session.createNativeQuery("DELETE FROM users").executeUpdate();
            tx.commit();
        }
    }

    @Test
    @DisplayName("Сохранение пользователя и поиск по логину")
    void testSaveAndFindByUsername() {
        String username = "alex";
        String password = "qwerty123";
        String hashed = userDAO.hashPassword(password);
        User user = new User(username, hashed);
        userDAO.save(user);

        User found = userDAO.findByUsername(username);
        assertNotNull(found);
        assertEquals(username, found.getUsername());
        // Проверяем, что пароль совпадает с хешем
        assertTrue(BCrypt.checkpw(password, found.getPasswordHash()));
    }

    @Test
    @DisplayName("Поиск несуществующего пользователя возвращает null")
    void testFindByUsernameNotFound() {
        User found = userDAO.findByUsername("unknown");
        assertNull(found);
    }


    @Test
    @DisplayName("Хеширование пароля создаёт корректный BCrypt-хеш")
    void testHashPassword() {
        String plain = "securepass";
        String hashed = userDAO.hashPassword(plain);
        assertNotNull(hashed);
        assertTrue(hashed.startsWith("$2a$"));
        assertTrue(BCrypt.checkpw(plain, hashed));
        assertFalse(BCrypt.checkpw("wrong", hashed));
    }

    @Test
    @DisplayName("Проверка пароля — верный пароль")
    void testCheckPasswordCorrect() {
        String plain = "mypass";
        String hashed = userDAO.hashPassword(plain);
        assertTrue(userDAO.checkPassword(plain, hashed));
    }

    @Test
    @DisplayName("Проверка пароля — неверный пароль")
    void testCheckPasswordWrong() {
        String plain = "mypass";
        String hashed = userDAO.hashPassword(plain);
        assertFalse(userDAO.checkPassword("wrongpass", hashed));
    }
}