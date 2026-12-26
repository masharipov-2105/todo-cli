package com.masharipov2105.todo.repository;

import com.masharipov2105.todo.domain.Task;
import org.hibernate.SessionFactory;

import java.util.List;

public class HibernateTaskRepository implements TaskRepository {

    private final SessionFactory sessionFactory;

    public HibernateTaskRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Task createTask(Task task) {
        return sessionFactory.fromTransaction(session -> {
            session.persist(task);
            return task;
        });
    }

    @Override
    public List<Task> findAll() {
        return sessionFactory.fromTransaction(session ->
            session.createQuery("from Task", Task.class).getResultList()
        );
    }

    @Override
    public List<Task> findByStatus(boolean status) {
        return sessionFactory.fromTransaction(session ->
            session.createQuery("from Task where status = :status", Task.class)
                .setParameter("status", status)
                .getResultList()
        );
    }

    @Override
    public Task findById(int id) {
        return sessionFactory.fromTransaction(session ->
            session.find(Task.class, id)
        );
    }

    @Override
    public Task findByTitle(String title) {
        return sessionFactory.fromTransaction(session ->
            session.createQuery("from Task where title = :title", Task.class)
                .setParameter("title", title)
                .uniqueResult()
        );
    }

    @Override
    public Task updateTask(int id, Task task) {
        return sessionFactory.fromTransaction(session -> {
            task.setId(id);
            return session.merge(task);
        });
    }

    @Override
    public Task updateStatus(int id, boolean status) {
        return sessionFactory.fromTransaction(session -> {
            Task task = session.find(Task.class, id);
            if (task == null) {
                return null;
            }
            task.setStatus(status);
            return task;
        });
    }

    @Override
    public boolean delete(int id) {
        return sessionFactory.fromTransaction(session -> {
            Task task = session.find(Task.class, id);
            if (task == null) {
                return false;
            }
            session.remove(task);
            return true;
        });
    }
}