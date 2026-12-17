package com.masharipov2105.todo.dto;

public class UpdateTaskRequest{

	//fields
	private String title;
	private String description;

	//empty constructor
	public UpdateTaskRequest(){}

	//getter 
	public String getTitle(){

		return this.title;
	}

	public String getDescription(){

		return this.description;
	}

	//setter
	public void setTitle(String newTitle){

		this.title = newTitle;
	}

	public void setDescription(String newDescription){

		this.description = newDescription;
	}
}