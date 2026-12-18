package ru.mykurs.taskmanager.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import ru.mykurs.taskmanager.entity.Task;
import ru.mykurs.taskmanager.util.HibernateUtil;

public class TaskDAO {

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