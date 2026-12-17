package com.masharipov2105.todo.exception;

public class DuplicateTaskException extends TodoException{

	//fields
	private String title;

	//constructor
	public DuplicateTaskException(String title_){

		//initialize
		super("Task already exists: " + title_);
		this.title = title_;
	}

	//getter
	public String getTitle(){

		return this.title;
	}
}