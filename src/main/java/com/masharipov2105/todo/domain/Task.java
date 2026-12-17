package com.masharipov2105.todo.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task{

	//fields
	private int id;
	private String title;
	private String description;
	private boolean status;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	//constructor
	public Task(int id_, String title_, String description_, boolean status_, LocalDateTime createdAt_, LocalDateTime updatedAt_){

		//initialize
		this.id = id_;
		this.title = title_;
		this.description = description_;
		this.status = status_;
		this.createdAt = createdAt_;
		this.updatedAt = updatedAt_;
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

	public LocalDateTime getUpdatedAt(){

		return this.updatedAt;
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

	public void setUpdatedAt(LocalDateTime newUpdatedAt){

		this.updatedAt = newUpdatedAt;
	}
}