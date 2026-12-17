package com.masharipov2105.todo.exception;

public class TaskNotFoundException extends TodoException{

    //fields
	private int taskId;

	//constructor
	public TaskNotFoundException(int taskId_){

		//initialize
		super("task not found: id = " + taskId_);
		this.taskId = taskId_;
	}

	//getter
	public int getTaskId(){

		return this.taskId;
	}
}