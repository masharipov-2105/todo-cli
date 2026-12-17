package com.masharipov2105.todo.exception;

public class CommandNotFoundException extends TodoException{

	//fields
	private String commmand;

	//constructor
	public CommandNotFoundException(String command_){

		//initialize
		super("Unknown command: " + command_);
		this.commmand = command_;
	}

	//getter
	public String getCommand(){

		return this.commmand;
	}
}