package com.masharipov2105.todo.controller;

import com.masharipov2105.todo.service.*;
import com.masharipov2105.todo.exception.*;
import com.masharipov2105.todo.dto.*;

import java.util.Scanner;
import java.util.List;
import java.util.Arrays;
import java.time.format.DateTimeFormatter;

public class CommandHandler{

	//fields
	private TaskService service;
	private Scanner scanner;
	private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH-mm");

	//constructor
	public CommandHandler(TaskService service_, Scanner scanner_){

		//initialize
		this.service = service_;
		this.scanner = scanner_;
	}

	//mothods

	public Boolean handleHelp(String[] parts){

		if (parts.length != 1){

			throw new ValidationException("Usage: help");
		}

		String commandsList = "\nAvailable commands:\n\n" + 
  							  "create                          Create a new task (interactive: title, description)\n" +
  							  "list all                        List all tasks\n" +
  							  "list done                       List completed tasks\n" +
  							  "list undone                     List not completed tasks\n" +
  							  "find id <n>                     Find task by ID\n" +
  							  "find title <title>              Find task by title\n" +
  							  "status <id> done                Mark task as done\n" +
  							  "status <id> undone              Mark task as undone\n" +
  							  "update                          Update task title/description (interactive: id, title, description)\n" +
 							  "delete <id>                     Delete task by ID\n" +
  							  "help                            Show this help\n" + 
  							  "exit                            Exit the application\n";

		System.out.println(commandsList);
		return true;
	}

	public Boolean handleCreate(String[] parts){

		if (parts.length != 1){

			throw new ValidationException("Usage: create");
		}

		System.out.print("enter title: ");
		String title = this.scanner.nextLine();

		System.out.print("enter description: ");
		String description = this.scanner.nextLine();

		CreateTaskRequest request = new CreateTaskRequest(

			title,
			description,
			false
		);

		TaskResponse response = this.service.createTask(request);
		printResponse(response);

		return true;
	}

	public boolean handleFind(String[] parts){

		if (parts.length <= 2){

			throw new ValidationException("Usage: find id <n> or find title <title>");
		}

		if (parts[1].equals("id")){

			try{

				Integer id = Integer.parseInt(parts[2]);
				TaskResponse resp = this.service.findById(id);
				if (resp != null){

					printResponse(resp);
				} else{

					System.out.println("Task not found");
				}
			} catch(NumberFormatException e){

				throw new ValidationException("Id must be a number");
			}
		} else if (parts[1].equals("title")){

			String title = String.join(" ", Arrays.copyOfRange(parts, 2, parts.length));

			TaskResponse resp = this.service.findByTitle(title);

			if (resp != null){

				printResponse(resp);
			} else{

				System.out.println("Task not found");
			}
		} else{

			throw new ValidationException("Usage: find id <n> or find title <title>");
		}
		return true;
	}

	public Boolean handleList(String[] parts){

		if (parts.length != 2){

			throw new ValidationException("Usage: list all|done|undone");
		}

		if (parts[1].equals("all")){

			List<TaskResponse> response = this.service.findAll();

			if (response.isEmpty()){

				throw new ValidationException("Your task list is empty");
			} else{

				for (TaskResponse i : response){

					printResponse(i);
				}
			}

		} else if (parts[1].equals("done")){

			List<TaskResponse> response = this.service.findByStatus(true);

			if (response.isEmpty()){

				System.out.println("Your task list is empty");
			} else{

				for (TaskResponse i : response){

					printResponse(i);
				}
			}
		} else if (parts[1].equals("undone")){

			List<TaskResponse> response = this.service.findByStatus(false);

			if (response.isEmpty()){

				System.out.println("Your task list is empty");
			} else{

				for (TaskResponse i : response){

					printResponse(i);
				}
			}
		} else{

			throw new ValidationException("Usage: list all|done|undone");
		}
		return true;
	}

	public Boolean handleStatus(String[] parts){

		if (parts.length != 3){

			throw new ValidationException("Usage: status <id> done or undone");
		}

		try{

			int id = Integer.parseInt(parts[1]);

			if (parts[2].equals("done")){

				TaskResponse resp = this.service.updateStatus(id, true);

				if (resp != null){

					printResponse(resp);
				} else{

					throw new TaskNotFoundException(id);
				}
			} else if (parts[2].equals("undone")){

				TaskResponse resp = this.service.updateStatus(id, false);

				if (resp != null){

					printResponse(resp);
				} else{

					throw new TaskNotFoundException(id);
				}
				
			} else{

				throw new CommandNotFoundException(parts[2]);
			}
		} catch(NumberFormatException e){

			throw new ValidationException("Id must be a number");
		}

		return true;
	}

	public Boolean handleUpdate(String[] parts){

		if (parts.length != 1){

			throw new ValidationException("Usage: create");
		}

		UpdateTaskRequest updatedTask = new UpdateTaskRequest();

		System.out.print("enter id: ");

		try{

			int id = Integer.parseInt(this.scanner.nextLine());

			System.out.print("enter new title or press enter to skip: ");
			String newTitle = this.scanner.nextLine();

			System.out.print("enter new description or press enter to skip: ");
			String newDescription = this.scanner.nextLine();

			if (newTitle != null && !newTitle.isEmpty()){

				updatedTask.setTitle(newTitle);
			}

			if (newDescription != null && !newDescription.isEmpty()){

				updatedTask.setDescription(newDescription);
			}

			TaskResponse resp = this.service.updateTask(id, updatedTask);
			printResponse(resp);
		} catch (NumberFormatException e){

			throw new ValidationException("Id must be a number");
		}
		return true;
	}

	public Boolean handleDelete(String parts[]){

		if (parts.length != 2){

			throw new ValidationException("Usage: delete <id>");
		}

		try{

			int id = Integer.parseInt(parts[1]);

			boolean result = this.service.deleteTask(id);

			if (result){

				System.out.println("deleted task id: " + id);
			} else{

				System.out.println("error deleted task id: " + id);
			}
		} catch (NumberFormatException e) {
			
			throw new ValidationException("Id must be a number");
		}
		
		return true;
	}

	public Boolean handleExit(String[] parts){

		if (parts.length != 1){

			throw new ValidationException("Usage: exit");
		}

		System.out.println("Goodbye!");
		return false;
	}
	public void printResponse(TaskResponse resp){

		System.out.println(String.format(
			"%d | %s | %s | %b | %s", 
			resp.getId(), 
			resp.getTitle(), 
			resp.getDescription(),
			resp.getStatus(),
			resp.getCreatedAt().format(formatter)
		));
	}
}