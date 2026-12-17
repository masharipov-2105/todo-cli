package com.masharipov2105.todo.dto;

public class CreateTaskRequest{

	//fields
	private String title;
	private String description;
	private boolean status;

	//constructor
	public CreateTaskRequest(String title_, String description_, boolean status_){

        //initialize
		this.title = title_;
		this.description = description_;
		this.status = status_;
	}

	//getter
	public String getTitle(){

		return this.title;
	}

	public String getDescription(){

		return this.description;
	}

	public boolean getStatus(){

		return this.status;
	}

	//setter
	public void setTitle(String newTitle){

		this.title = newTitle;
	}

	public void setDescription(String newDescription){

		this.description = newDescription;
	}

	public void setStatus(boolean newStatus){

		this.status = newStatus;
	}
}