package com.masharipov2105.todo.exception;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ServiceUnavailableExceptionTest{

	@Test
	void messageException(){

		ServiceUnavailableException exp = assertThrows(

			ServiceUnavailableException.class,
			() -> {throw new ServiceUnavailableException("error message");}
		);

		assertEquals("error message", exp.getMessage());
	}

	@Test
	void messageAndCause(){

		ServiceUnavailableException causeObj = new ServiceUnavailableException("connection error");

		ServiceUnavailableException exp = assertThrows(

			ServiceUnavailableException.class,
			() -> {throw new ServiceUnavailableException("error message", causeObj);}
		);

		assertEquals("connection error", exp.getCause().getMessage());
	}
}