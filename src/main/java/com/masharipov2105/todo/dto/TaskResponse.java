package com.masharipov2105.todo.dto;

import java.time.LocalDateTime;

public class TaskResponse{

	//fields
	private int id;
	private String title;
	private String description;
	private boolean status;
	private LocalDateTime createdAt;

    //constructor
	public TaskResponse(int id_, String title_, String description_, boolean status_, LocalDateTime createdAt_){

		//initialize
		this.id = id_;
		this.title = title_;
		this.description = description_;
		this.status = status_;
		this.createdAt = createdAt_;
	}

	//getter
	public int getId(){

		return this.id;
	}

	public String getTitle(){

		return this.title;
	}

	public String getDescription(){

		return this.description;
	}

	public boolean getStatus(){

		return this.status;
	}

	public LocalDateTime getCreatedAt(){

		return this.createdAt;
	}

	//setter
	public void setId(int newId){

		this.id = newId;
	}

	public void setTitle(String newTitle){

		this.title = newTitle;
	}

	public void setDescription(String newDescription){

		this.description = newDescription;
	}

	public void setStatus(boolean newStatus){

		this.status = newStatus;
	}

	public void setCreatedAt(LocalDateTime newCreatedAt){

		this.createdAt = newCreatedAt;
	}
}