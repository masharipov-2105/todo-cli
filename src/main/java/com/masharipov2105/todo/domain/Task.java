package com.masharipov2105.todo.domain;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "tasks")
public class Task{

	//fields
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(nullable = false, unique = true)
	private String title;

	@Column(nullable = false)
	private String description;
	
	@Column(nullable = false)
	private boolean status;

	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;

	@Column(name = "updated_at", nullable = false)
	private LocalDateTime updatedAt;

	//constructor
	public Task(String title_, String description_, boolean status_, LocalDateTime createdAt_, LocalDateTime updatedAt_){

		//initialize
		this.title = title_;
		this.description = description_;
		this.status = status_;
		this.createdAt = createdAt_;
		this.updatedAt = updatedAt_;
	}

	//overloading contructor
	public Task() {}

	//getter
	public Integer getId(){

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
	public void setId(Integer newId){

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