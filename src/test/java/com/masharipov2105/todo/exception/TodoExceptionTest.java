package com.masharipov2105.todo.exception;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TodoExceptionTest{

	@Test
	void singleMessage(){

		RuntimeException exp = assertThrows(
			TodoException.class, 
			() -> {throw new TodoException("error message");}
		);
		assertEquals("error message", exp.getMessage());
	}

	@Test
	void bothParametr(){

		TodoException causeParam = new TodoException("todo error");

		RuntimeException exp = assertThrows(
			TodoException.class,
			() -> {throw new TodoException("error message", causeParam);}
		);

		assertEquals("todo error", exp.getCause().getMessage());
	}
}