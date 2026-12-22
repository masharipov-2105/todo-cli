package com.masharipov2105.todo.service;

import com.masharipov2105.todo.dto.*;
import com.masharipov2105.todo.domain.Task;
import com.masharipov2105.todo.exception.*;
import com.masharipov2105.todo.repository.TaskRepository;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class TaskServiceImpl implements TaskService{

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
	public TaskResponse createTask(CreateTaskRequest request) throws DuplicateTaskException{

		Task exisits = this.repository.findByTitle(request.getTitle());

		if (exisits != null){

			throw new DuplicateTaskException(exisits.getTitle());
		}

		Task respone = this.repository.createTask(new Task(

			request.getTitle(),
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
	public TaskResponse findById(int id){

		Task response = this.repository.findById(id);

		if (response != null){

			return taskToResponse(response);
		}
		return null;
	}

	@Override
	public TaskResponse findByTitle(String title){

		Task response = this.repository.findByTitle(title);

		if (response != null){

			return taskToResponse(response);
		}

		return null;
	}

	@Override
	public TaskResponse updateTask(int id, UpdateTaskRequest request) throws TaskNotFoundException, DuplicateTaskException{

		Task taskNow = this.repository.findById(id);

		if (taskNow == null){

			throw new TaskNotFoundException(id);
		}

		if (request.getTitle() != null){

			if (this.repository.findByTitle(request.getTitle()) != null && this.repository.findByTitle(request.getTitle()).getId() != id){

				throw new DuplicateTaskException(request.getTitle());
			}
			taskNow.setTitle(request.getTitle());
		}

		if (request.getDescription() != null){

			taskNow.setDescription(request.getDescription());
		}

		return taskToResponse(this.repository.updateTask(id, taskNow));
	}

	@Override
	public TaskResponse updateStatus(int id, boolean status) throws TaskNotFoundException{

		Task response = this.repository.findById(id);

		if (response != null){

			return taskToResponse(this.repository.updateStatus(id, status));
		}

		throw new TaskNotFoundException(id);
	}

	@Override
	public boolean deleteTask(int id) throws TaskNotFoundException{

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