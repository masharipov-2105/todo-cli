package com.masharipov2105.todo.exception;

public class TodoException extends RuntimeException{

	public TodoException(String message){

		super(message);
	}

	//overloading constructor
	public TodoException(String message, Throwable cause){

		super(message, cause);
	}
}