package ru.mykurs.taskmanager.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import ru.mykurs.taskmanager.entity.Task;
import ru.mykurs.taskmanager.util.HibernateUtil;
import org.hibernate.query.Query;
import java.util.List;

public class TaskDAO {

    // Получить все задачи конкретного пользователя, отсортированные по сроку
    public List<Task> getAllTasks(Long userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Task> query = session.createQuery(
                    "FROM Task WHERE user.id = :userId ORDER BY due_date ASC", Task.class);
            query.setParameter("userId", userId);
            return query.list();
        }
    }

    // Сохранить новую задачу (должна быть уже привязана к пользователю)
    public void saveTask(Task task) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(task);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            throw new RuntimeException("Ошибка сохранения задачи", e);
        }
    }
}