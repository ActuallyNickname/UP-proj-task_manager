package ru.mykurs.taskmanager.dao;

import org.hibernate.Session;
import org.hibernate.query.Query;
import ru.mykurs.taskmanager.entity.User;
import ru.mykurs.taskmanager.util.HibernateUtil;

public class UserDAO {

    // Найти пользователя по имени
    public User findByUsername(String username) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<User> query = session.createQuery("FROM User WHERE username = :username", User.class);
            query.setParameter("username", username);
            return query.uniqueResult();
        }
    }

    // Сохранить нового пользователя (пароль уже хеширован)
    public void save(User user) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            session.save(user);
            session.getTransaction().commit();
        }
    }
}