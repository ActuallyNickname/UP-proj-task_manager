package ru.mykurs.taskmanager.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.junit.jupiter.api.*;
import ru.mykurs.taskmanager.entity.Task;
import ru.mykurs.taskmanager.entity.User;
import ru.mykurs.taskmanager.util.HibernateUtil;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TaskDAOTest {

    private TaskDAO taskDAO;
    private User testUser;

    @BeforeEach
    void setUp() {
        taskDAO = new TaskDAO();

        // Очищаем таблицы и создаём свежего пользователя
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.createNativeQuery("DELETE FROM tasks").executeUpdate();
            session.createNativeQuery("DELETE FROM users").executeUpdate();
            tx.commit();
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            testUser = new User("testuser", "hashedpassword");
            session.save(testUser);
            tx.commit();
        }
    }

    @Test
    @DisplayName("Сохранение задачи")
    void testSaveTask() {
        Task task = new Task(
                "Test Task",
                "Description",
                LocalDate.now().plusDays(5),
                "простая",
                null
        );
        task.setUser(testUser);
        taskDAO.saveTask(task);

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Task saved = session.get(Task.class, task.getId());
            assertNotNull(saved);
            assertEquals("Test Task", saved.getTitle());
            assertEquals(testUser.getId(), saved.getUser().getId());
        }
    }
}