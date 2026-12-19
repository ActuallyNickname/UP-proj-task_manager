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
import java.util.List;

@WebServlet("/tasks")
public class TaskListServlet extends HttpServlet {
    private TaskDAO taskDAO = new TaskDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        User user = (User) req.getSession().getAttribute("currentUser");
        List<Task> tasks = taskDAO.getAllTasks(user.getId());
        req.setAttribute("tasks", tasks);
        req.setAttribute("user", user);
        req.getRequestDispatcher("/WEB-INF/views/list.jsp").forward(req, resp);
    }
}