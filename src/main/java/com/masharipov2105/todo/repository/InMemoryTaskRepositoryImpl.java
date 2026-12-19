package com.masharipov2105.todo.repository;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import com.masharipov2105.todo.domain.Task;

public class InMemoryTaskRepositoryImpl implements TaskRepository{

	//fields
	private final Map<Integer, Task> memory = new LinkedHashMap<>();
	private int nextId = 1;

	//overriding interface methods
	@Override
	public Task createTask(Task task){

		task.setId(nextId++);
		memory.put(task.getId(), task);

		return task;
	}

	@Override
	public List<Task> findAll(){

		return new ArrayList<>(memory.values());
	}

	@Override
	public List<Task> findByStatus(boolean status){

		List<Task> result = new ArrayList<>();

		for (Task i : memory.values()){

			if (i.getStatus() == status){

				result.add(i);
			}
		}

		return result;
	}

	@Override
	public Task findById(int id){

		return memory.get(id);
	}

	@Override
	public Task findByTitle(String title){

		for (Task result : memory.values()){

			if (result != null && result.getTitle().equals(title)){

				return result;
			}
		}

		return null;
	}

	@Override
	public Task updateTask(int id, Task task){

		Task exists = memory.get(id);

		if (exists == null){

			return null;
		}

		task.setId(id);
		memory.put(id, task);

		return task;
	}

	@Override
	public Task updateStatus(int id, boolean status){

		Task exists = memory.get(id);

		if (exists == null){

			return null;
		}
		
		exists.setStatus(status);

		return exists;
	}

	@Override
	public boolean delete(int id){

		Task exists = memory.remove(id);

		if (exists == null){

			return false;
		}

		return true;
	}
}