package ru.mykurs.taskmanager.servlet;

import ru.mykurs.taskmanager.dao.TaskDAO;
import ru.mykurs.taskmanager.entity.Task;
import ru.mykurs.taskmanager.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

@WebServlet("/add")
public class TaskAddServlet extends HttpServlet {
    private TaskDAO taskDAO = new TaskDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        req.getRequestDispatcher("/WEB-INF/views/form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        User user = (User) req.getSession().getAttribute("currentUser");

        String title = req.getParameter("title");
        String description = req.getParameter("description");
        LocalDate dueDate = LocalDate.parse(req.getParameter("dueDate"));
        String volume = req.getParameter("volume");

        Task task = new Task(title, description, dueDate, volume, null);
        task.setUser(user);
        taskDAO.saveTask(task);
        resp.sendRedirect(req.getContextPath() + "/tasks");
    }
}