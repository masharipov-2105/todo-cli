package com.masharipov2105.todo.service;

import com.masharipov2105.todo.dto.*;
import com.masharipov2105.todo.exception.*;

import java.util.List;

public interface TaskService{

	TaskResponse createTask(CreateTaskRequest request) throws DuplicateTaskException, ValidationException;
	List<TaskResponse> findAll();
	List<TaskResponse> findByStatus(boolean status);
	TaskResponse findById(int id) throws ValidationException;
	TaskResponse findByTitle(String title) throws ValidationException;
	TaskResponse updateTask(int id, UpdateTaskRequest request) throws TaskNotFoundException, DuplicateTaskException, ValidationException;
	TaskResponse updateStatus(int id, boolean status) throws TaskNotFoundException, ValidationException;
	boolean deleteTask(int id) throws TaskNotFoundException, ValidationException;
}