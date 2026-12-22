package com.masharipov2105.todo.service;

import com.masharipov2105.todo.dto.*;
import com.masharipov2105.todo.exception.*;

import java.util.List;

public interface TaskService{

	TaskResponse createTask(CreateTaskRequest request) throws DuplicateTaskException;
	List<TaskResponse> findAll();
	List<TaskResponse> findByStatus(boolean status);
	TaskResponse findById(int id);
	TaskResponse findByTitle(String title);
	TaskResponse updateTask(int id, UpdateTaskRequest request) throws TaskNotFoundException, DuplicateTaskException;
	TaskResponse updateStatus(int id, boolean status) throws TaskNotFoundException;
	boolean deleteTask(int id) throws TaskNotFoundException;
}