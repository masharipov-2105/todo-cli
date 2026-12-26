package com.masharipov2105.todo.service;

import com.masharipov2105.todo.dto.*;
import com.masharipov2105.todo.domain.Task;
import com.masharipov2105.todo.exception.*;
import com.masharipov2105.todo.repository.TaskRepository;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class TaskServiceImpl implements TaskService{

	//constanta fields
	static final int TITLE_MIN_LENGTH = 3;
	static final int TITLE_MAX_LENGTH = 100;
	static final int DESCRIPTION_MIN_LENGTH = 3;
	static final int DESCRIPTION_MAX_LENGTH = 1000;
	
	//fields
	private TaskRepository repository;
	private LocalDateTime realTime;
	
	//constructor;
	public TaskServiceImpl(TaskRepository repository_, LocalDateTime realTime_){
	
		//initialize
		this.repository = repository_;
		this.realTime = realTime_;
	}
	
	//overriding
	@Override
	public TaskResponse createTask(CreateTaskRequest request) throws DuplicateTaskException, ValidationException{
	
		if (request == null) {
	
		    throw new ValidationException("Request must not be null");
		}
	
		if (request.getTitle() == null) {
	
		    throw new ValidationException("Title must not be null");
		}

		if (request.getTitle().strip().isEmpty()){

			throw new ValidationException("Title must not be empty");
		}
	
		if (request.getTitle().strip().length() < TITLE_MIN_LENGTH || request.getTitle().strip().length() > TITLE_MAX_LENGTH) {
	
		    throw new ValidationException("Title length must be between " + TITLE_MIN_LENGTH + " and " + TITLE_MAX_LENGTH + " characters");
		}
	
		if (request.getDescription() == null || request.getDescription().strip().length() < DESCRIPTION_MIN_LENGTH || request.getDescription().strip().length() > DESCRIPTION_MAX_LENGTH){
	
			throw new ValidationException("Description length must be between " + DESCRIPTION_MIN_LENGTH + " and " + DESCRIPTION_MAX_LENGTH + " characters");
		}
	
		Task exisits = this.repository.findByTitle(request.getTitle().strip());
	
		if (exisits != null){
	
			throw new DuplicateTaskException(exisits.getTitle());
		}
	
		Task respone = this.repository.createTask(new Task(
			request.getTitle().strip(),
			request.getDescription(),
			request.getStatus(),
			this.realTime,
			this.realTime
		));
	
		TaskResponse taskResponse = new TaskResponse(
			respone.getId(),
			respone.getTitle(),
			respone.getDescription(),
			respone.getStatus(),
			respone.getCreatedAt()
		);
	
		return taskResponse;
	}
	
	@Override
	public List<TaskResponse> findAll(){
	
		List<Task> response = this.repository.findAll();
		ArrayList<TaskResponse> result = new ArrayList<>();
	
		if (!response.isEmpty()){
	
			for (Task i : response){
	
				result.add(taskToResponse(i));
			}
		}
	
		return result;
	}
	
	@Override
	public List<TaskResponse> findByStatus(boolean status){
	
		List<Task> response = this.repository.findByStatus(status);
		ArrayList<TaskResponse> result = new ArrayList<>();
	
		if (!response.isEmpty()){
	
			for (Task i : response){
	
				result.add(taskToResponse(i));
			}
		}
	
		return result;
	}
	
	@Override
	public TaskResponse findById(int id) throws ValidationException{
	
		if (id <= 0){
	
			throw new ValidationException("Id must be positive");
		}
	
		Task response = this.repository.findById(id);
	
		if (response != null){
	
			return taskToResponse(response);
		}
	
		return null;
	}
	
	@Override
	public TaskResponse findByTitle(String title) throws ValidationException{
	
		if (title == null){
	
			throw new ValidationException("Title must not be null");
		}
	
		if (title.strip().length() < TITLE_MIN_LENGTH || title.strip().length() > TITLE_MAX_LENGTH){
	
			throw new ValidationException("Title length must be between " + TITLE_MIN_LENGTH + " and " + TITLE_MAX_LENGTH + " characters");
		}
	
		Task response = this.repository.findByTitle(title);
	
		if (response != null){
	
			return taskToResponse(response);
		}
	
		return null;
	}
	
	@Override
	public TaskResponse updateTask(int id, UpdateTaskRequest request) throws TaskNotFoundException, DuplicateTaskException, ValidationException{
	
		if (id <= 0){
	
			throw new ValidationException("Id must be positive");
		}
	
		Task taskNow = this.repository.findById(id);
	
		if (taskNow == null){
	
			throw new TaskNotFoundException(id);
		}
	
		if (request == null) {
	
		    throw new ValidationException("Request must not be null");
		}
	
		if (request.getTitle() != null){
	
			if (request.getTitle().strip().length() < TITLE_MIN_LENGTH || request.getTitle().strip().length() > TITLE_MAX_LENGTH){
	
				throw new ValidationException("Title length must be between " + TITLE_MIN_LENGTH + " and " + TITLE_MAX_LENGTH + " characters");
			}
	
			if (this.repository.findByTitle(request.getTitle().strip()) != null && this.repository.findByTitle(request.getTitle().strip()).getId() != id){
	
				throw new DuplicateTaskException(request.getTitle());
			}
	
			taskNow.setTitle(request.getTitle().strip());
			taskNow.setUpdatedAt(this.realTime);
		}
	
		if (request.getDescription() != null){
	
			if (request.getDescription().strip().length() < DESCRIPTION_MIN_LENGTH || request.getDescription().strip().length() > DESCRIPTION_MAX_LENGTH){
	
				throw new ValidationException("Description length must be between " + DESCRIPTION_MIN_LENGTH + " and " + DESCRIPTION_MAX_LENGTH + " characters");
			}
	
			taskNow.setDescription(request.getDescription());
			taskNow.setUpdatedAt(this.realTime);
		}

	
		return taskToResponse(this.repository.updateTask(id, taskNow));
	}
	
	@Override
	public TaskResponse updateStatus(int id, boolean status) throws TaskNotFoundException, ValidationException{
	
		if (id <= 0){
	
			throw new ValidationException("Id must be positive");
		}
	
		Task response = this.repository.findById(id);
	
		if (response != null){
	
			return taskToResponse(this.repository.updateStatus(id, status));
		}
	
		throw new TaskNotFoundException(id);
	}
	
	@Override
	public boolean deleteTask(int id) throws TaskNotFoundException, ValidationException{
	
		if (id <= 0){
	
			throw new ValidationException("Id must be positive");
		}
	
		Task response = this.repository.findById(id);
	
		if (response != null){
	
			return this.repository.delete(id);
		}
	
		throw new TaskNotFoundException(id);
	}
	
	private TaskResponse taskToResponse(Task task){
	
		return new TaskResponse(
			task.getId(),
			task.getTitle(),
			task.getDescription(),
			task.getStatus(),
			task.getCreatedAt()
		);
	}
}