package ru.mykurs.taskmanager.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.junit.jupiter.api.*;
import ru.mykurs.taskmanager.entity.User;
import ru.mykurs.taskmanager.util.HibernateUtil;

import static org.junit.jupiter.api.Assertions.*;

class UserDAOTest {

    private UserDAO userDAO;

    @BeforeEach
    void setUp() {
        userDAO = new UserDAO();

        // Очищаем таблицу users перед каждым тестом
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.createNativeQuery("DELETE FROM users").executeUpdate();
            tx.commit();
        }
    }

    @Test
    @DisplayName("Сохранение пользователя и поиск по логину")
    void testSaveAndFindByUsername() {
        User user = new User("alex", "hashedpassword");
        userDAO.save(user);

        User found = userDAO.findByUsername("alex");
        assertNotNull(found);
        assertEquals("alex", found.getUsername());
        assertEquals("hashedpassword", found.getPasswordHash());
    }

    @Test
    @DisplayName("Поиск несуществующего пользователя возвращает null")
    void testFindByUsernameNotFound() {
        User found = userDAO.findByUsername("unknown");
        assertNull(found);
    }
}