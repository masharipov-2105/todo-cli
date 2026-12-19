package com.masharipov2105.todo.repository;

import com.masharipov2105.todo.domain.Task;
import java.util.List;

public interface TaskRepository{

	//abstract methods
	Task createTask(Task task);
	List<Task> findAll();
	List<Task> findByStatus(boolean status);
	Task findById(int id);
	Task findByTitle(String title);
	Task updateTask(int id, Task task);
	Task updateStatus(int id, boolean status);
	boolean delete(int id);
}