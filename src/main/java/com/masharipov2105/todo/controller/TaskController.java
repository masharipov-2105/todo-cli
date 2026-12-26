package com.masharipov2105.todo.controller;

import com.masharipov2105.todo.service.TaskService;

import java.util.Scanner;

import java.util.function.Function;
import java.util.Map;
import java.util.HashMap;

import com.masharipov2105.todo.exception.*;
import com.masharipov2105.todo.service.*;

public class TaskController{

	//fields
	private TaskService service;
	private Scanner scanner;
	private CommandHandler handler;
	private Map<String, Function<String[], Boolean>> commands;
	private String banner = "===========================================\n" +
	                        "==              To-do app                ==\n" + 
	                        "===========================================\n";

	//constructor
	public TaskController(TaskService service_){

		//initialize
		this.service = service_;
		this.scanner = new Scanner(System.in);
		this.handler = new CommandHandler(this.service, this.scanner);
		this.commands = new HashMap<>();
		this.commands.put("exit", parts -> handler.handleExit(parts));
		this.commands.put("list", parts -> handler.handleList(parts));
		this.commands.put("create", parts -> handler.handleCreate(parts));
		this.commands.put("find", parts -> handler.handleFind(parts));
		this.commands.put("status", parts -> handler.handleStatus(parts));
		this.commands.put("update", parts -> handler.handleUpdate(parts));
		this.commands.put("delete", parts -> handler.handleDelete(parts));
		this.commands.put("help", parts -> handler.handleHelp(parts));
	}

	//methodes
	public void start(){

		System.out.println(this.banner);
		boolean running = true;
		while(running){

			System.out.print("todo> ");
			String line = this.scanner.nextLine().trim();
			if (line.isEmpty()){

				continue;
			}

			String[] parts = line.split("\\s+");

			try{

				Function<String[], Boolean> cmd = commands.get(parts[0]);

				if (cmd == null){

					throw new CommandNotFoundException(parts[0]);
				}

				running = cmd.apply(parts);
			} catch(TodoException e){

				System.out.println(e.getMessage());
			}
		}
	}
}