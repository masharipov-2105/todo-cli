package com.masharipov2105.todo;

import com.masharipov2105.todo.repository.*;
import com.masharipov2105.todo.service.*;
import com.masharipov2105.todo.controller.TaskController;
import com.masharipov2105.todo.util.HibernateUtil;
import org.hibernate.SessionFactory;

import java.time.LocalDateTime;

public class App {
    public static void main(String[] args){

        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        TaskRepository repository = new HibernateTaskRepository(sessionFactory);
        TaskService service = new TaskServiceImpl(repository, LocalDateTime.now());
        TaskController controller = new TaskController(service);

        controller.start();
        HibernateUtil.shutdown();
    }
}
