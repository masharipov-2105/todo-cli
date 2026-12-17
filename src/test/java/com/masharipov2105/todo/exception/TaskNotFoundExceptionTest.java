package com.masharipov2105.todo.exception;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TaskNotFoundExceptionTest{

	@Test
	void taskNotFound(){

		TaskNotFoundException exp = assertThrows(
			TaskNotFoundException.class,
			() -> {throw new TaskNotFoundException(1);}
		);

		assertEquals("task not found: id = 1", exp.getMessage());
	}

	@Test
	void idGetter(){

		TaskNotFoundException exp = new TaskNotFoundException(2);

		assertEquals(2, exp.getTaskId());
	}
}