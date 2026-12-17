package com.masharipov2105.todo.exception;

public class ServiceUnavailableException extends TodoException{

	//constructor
	public ServiceUnavailableException(String message){

		super(message);
	}

	//constructor overloading
	public ServiceUnavailableException(String message, Throwable cause){

		super(message, cause);
	}
}