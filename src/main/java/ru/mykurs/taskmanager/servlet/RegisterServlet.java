package ru.mykurs.taskmanager.servlet;

import ru.mykurs.taskmanager.dao.UserDAO;
import ru.mykurs.taskmanager.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            req.setAttribute("error", "Все поля обязательны");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        User existing = userDAO.findByUsername(username);
        if (existing != null) {
            req.setAttribute("error", "Пользователь с таким именем уже существует");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        String hashed = userDAO.hashPassword(password);
        User newUser = new User(username, hashed);
        userDAO.save(newUser);
        req.setAttribute("message", "Регистрация успешна. Теперь войдите.");
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }
}