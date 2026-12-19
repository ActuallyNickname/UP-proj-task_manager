package ru.mykurs.taskmanager.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.junit.jupiter.api.*;
import ru.mykurs.taskmanager.entity.Task;
import ru.mykurs.taskmanager.entity.User;
import ru.mykurs.taskmanager.util.HibernateUtil;
import java.util.List;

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


    @Test
    @DisplayName("Получение всех задач пользователя")
    void testGetAllTasks() {
        Task t1 = new Task("Task1", "desc1", LocalDate.now(), "простая", null);
        t1.setUser(testUser);
        Task t2 = new Task("Task2", "desc2", LocalDate.now().plusDays(3), "объёмная", 5);
        t2.setUser(testUser);
        taskDAO.saveTask(t1);
        taskDAO.saveTask(t2);

        List<Task> tasks = taskDAO.getAllTasks(testUser.getId());
        assertEquals(2, tasks.size());
        assertTrue(tasks.stream().anyMatch(t -> "Task1".equals(t.getTitle())));
        assertTrue(tasks.stream().anyMatch(t -> "Task2".equals(t.getTitle())));
    }
}