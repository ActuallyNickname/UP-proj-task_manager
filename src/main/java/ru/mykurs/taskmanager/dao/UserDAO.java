package ru.mykurs.taskmanager.dao;

import org.hibernate.Session;
import org.hibernate.query.Query;
import ru.mykurs.taskmanager.entity.User;
import ru.mykurs.taskmanager.util.HibernateUtil;
import org.mindrot.jbcrypt.BCrypt;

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


    // Проверка пароля
    public boolean checkPassword(String plainPassword, String hashed) {
        return BCrypt.checkpw(plainPassword, hashed);
    }

    // Хеширование пароля
    public String hashPassword(String plain) {
        return BCrypt.hashpw(plain, BCrypt.gensalt());
    }
}